package kh.edu.cstad.demo.service;

import kh.edu.cstad.demo.domain.Customer;
import kh.edu.cstad.demo.domain.KYC;
import kh.edu.cstad.demo.dto.CreateCustomerRequest;
import kh.edu.cstad.demo.dto.CustomerResponse;
import kh.edu.cstad.demo.dto.UpdateCustomerRequest;

import java.util.List;

public interface CustomerService {

    CustomerResponse findByPhoneNumber(String phoneNumber);
    CustomerResponse createNew(CreateCustomerRequest createCustomerRequest);
    List<CustomerResponse> findAll();
    CustomerResponse updateByPhoneNumber(String phoneNumber, UpdateCustomerRequest updateCustomerRequest);
    void deleteByPhoneNumber(String phoneNumber);
    void disableByPhoneNumber(String phoneNumber);

}
