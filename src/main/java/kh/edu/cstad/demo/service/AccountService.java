package kh.edu.cstad.demo.service;

import kh.edu.cstad.demo.domain.Customer;
import kh.edu.cstad.demo.dto.*;

import java.util.List;

public interface AccountService {
    AccountResponse createnew(CreateAccountRequest createAccountRequest);
     List<AccountResponse> getAllAccounts();
    AccountResponse getAccountByActNo(String actNo);
    List <AccountResponse> findAccountByCustomerPhoneNumber(String phoneNumber);
    void deleteAccountByActNo(String actNo);
    AccountResponse updateAccountByActNo(String actNo, UpdateAccountRequest updateAccountRequest);
    void disableAccountByAccountNumber(String accountNumber);

}
