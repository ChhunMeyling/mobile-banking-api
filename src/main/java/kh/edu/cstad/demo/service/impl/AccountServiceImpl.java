package kh.edu.cstad.demo.service.impl;

import kh.edu.cstad.demo.domain.Account;
import kh.edu.cstad.demo.domain.AccountType;
import kh.edu.cstad.demo.domain.Customer;
import kh.edu.cstad.demo.dto.AccountResponse;
import kh.edu.cstad.demo.dto.CreateAccountRequest;
import kh.edu.cstad.demo.dto.UpdateAccountRequest;
import kh.edu.cstad.demo.dto.UpdateCustomerRequest;
import kh.edu.cstad.demo.mapper.AccountMapper;
import kh.edu.cstad.demo.repository.AccountRepository;
import kh.edu.cstad.demo.repository.AccountTypeRepository;
import kh.edu.cstad.demo.repository.CustomerRepository;
import kh.edu.cstad.demo.service.AccountService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final AccountTypeRepository accountTypeRepository;
    private final AccountMapper accountMapper;

    @Override
    public AccountResponse createnew(CreateAccountRequest createAccountRequest) {

        //find Customer
        Customer customer = customerRepository.findByPhoneNumber(createAccountRequest.phoneNumber())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Customer Not Found"));

        AccountType accountType = accountTypeRepository.findByTypeName(createAccountRequest.typeName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Account Type Not Found"));


        Account account = accountMapper.toAccount(createAccountRequest);
        account.setActNo(UUID.randomUUID().toString().substring(0,8));
        account.setIsDeleted(false);
        account.setCustomer(customer);
        account.setAccountType(accountType);

        BigDecimal overLimit;
        switch (customer.getSegment().toLowerCase()) {
            case "gold" -> overLimit = BigDecimal.valueOf(50000);
            case "silver" -> overLimit = BigDecimal.valueOf(10000);
            case "regular" -> overLimit = BigDecimal.valueOf(5000);
            default -> {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unknown customer segment");
            }
        }
        account.setOverLimit(overLimit);

        accountRepository.save(account);

        return accountMapper.fromAccount(account);
    }
    @Override
    public List<AccountResponse> getAllAccounts() {
    List<Account> accounts = accountRepository.findAll();
        return accounts
                .stream()
                .map(accountMapper::fromAccount).toList();

    }

    @Override
    public AccountResponse getAccountByActNo(String actNo) {
        return accountRepository.findByActNo(actNo)
                .map(accountMapper::fromAccount)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Account Not Found"));

    }

    @Override
    public List<AccountResponse> findAccountByCustomerPhoneNumber(String phoneNumber) {
       List<Account> accounts = accountRepository.findByCustomerPhoneNumber(phoneNumber);
       if (accounts.isEmpty()) {
           throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Account Not Found for Customer Phone Number"+phoneNumber);

       }
       return accounts.stream()
               .map(accountMapper::fromAccount)
               .toList();

    }

    @Override
    public void deleteAccountByActNo(String actNo) {
        Account account = accountRepository
                .findByActNo(actNo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"AccountNo Not Found"));
        accountRepository.delete(account);
    }

    @Override
    public AccountResponse updateAccountByActNo(String actNo, UpdateAccountRequest updateAccountRequest) {
        Account account = accountRepository
                .findByActNo(actNo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"AccountNo Not Found"));
        accountMapper.toAccountPartially(updateAccountRequest,account);

        AccountType accountType = accountTypeRepository.findByTypeName(updateAccountRequest.typeName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Account Type Not Found"));
        account.setAccountType(accountType);
        account = accountRepository.save(account);
        return accountMapper.fromAccount(account);
    }

    @Override
    public void disableAccountByAccountNumber(String actNo) {
        Account account = accountRepository
                .findByActNo(actNo)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Account not found or already disabled"));

        account.setIsDeleted(true);
        accountRepository.save(account);
    }

}

