package kh.edu.cstad.demo.controller;

import jakarta.validation.Valid;
import kh.edu.cstad.demo.dto.*;
import kh.edu.cstad.demo.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController {
    private final AccountService accountService;

    //Account
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public AccountResponse createAccount(@Valid @RequestBody CreateAccountRequest createAccountRequest) {
        return accountService.createnew(createAccountRequest);
    }

    @GetMapping
    public List<AccountResponse> getAllAccounts() {
        return accountService.getAllAccounts();
    }

    @GetMapping("/{actNo}")
    public AccountResponse findByActNo(@PathVariable String actNo) {
        return accountService.getAccountByActNo(actNo);
    }

    @GetMapping("/customers/{phoneNumber}")
    public List<AccountResponse> findByCustomerPhoneNumber(@PathVariable String phoneNumber) {
        return accountService.findAccountByCustomerPhoneNumber(phoneNumber);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{actNo}")
    public void deleteByActNo(@PathVariable String actNo) {
        accountService.deleteAccountByActNo(actNo);
    }

    @PatchMapping("/{actNo}")
    public AccountResponse updateByActNo(@PathVariable String actNo, @RequestBody UpdateAccountRequest updateAccountRequest) {
        return accountService.updateAccountByActNo(actNo, updateAccountRequest);
    }
    @PatchMapping("/{accountNumber}/disable")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void disableAccount(@PathVariable String accountNumber) {
        accountService.disableAccountByAccountNumber(accountNumber);
    }

}
