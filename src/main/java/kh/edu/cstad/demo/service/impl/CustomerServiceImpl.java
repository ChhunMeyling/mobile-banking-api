package kh.edu.cstad.demo.service.impl;

import jakarta.transaction.Transactional;
import kh.edu.cstad.demo.domain.Customer;
import kh.edu.cstad.demo.domain.KYC;
import kh.edu.cstad.demo.dto.CreateCustomerRequest;
import kh.edu.cstad.demo.dto.CustomerResponse;
import kh.edu.cstad.demo.dto.UpdateCustomerRequest;
import kh.edu.cstad.demo.mapper.CustomerMapper;
import kh.edu.cstad.demo.repository.CustomerRepository;
import kh.edu.cstad.demo.service.CustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    @Override
    public CustomerResponse findByPhoneNumber(String phoneNumber) {
        return customerRepository
                .findByPhoneNumber(phoneNumber)
                .map(customerMapper::fromCustomer)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Customer Phone Number not found "));
    }



    //Customer insert imformation
    @Override
    public CustomerResponse createNew(CreateCustomerRequest createCustomerRequest) {

        //validat email
        if(customerRepository.existsByEmail(createCustomerRequest.email())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }

        //validate phone number
        if(customerRepository.existsByPhoneNumber(createCustomerRequest.phoneNumber())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone number already exists");
        }

        Customer customer = customerMapper.toCustomer(createCustomerRequest);

        customer.setIsDeleted(false);
        customer.setAcc(new ArrayList<>()); // user ទើបបង្កើត accounts ចឹង account គាត់គឺ 0 ដូច្នេះ innitialize arraylist បានន័យថា empty arraylist

        KYC kyc = new KYC();
       // kyc.setId(null);
        kyc.setNationalCardId(createCustomerRequest.nationalCardId());
        kyc.setIsVerified(false);
        kyc.setIsDeleted(false);
        kyc.setCustomer(customer);
        customer.setKyc(kyc);

        customerRepository.save(customer);


        return customerMapper.fromCustomer(customer);
    }

    @Override
    public List<CustomerResponse> findAll() {
        List<Customer> customers = customerRepository.findAll();

        return customers
                .stream()
                .map(customerMapper::fromCustomer).toList();
    }

    public CustomerResponse updateByPhoneNumber(String phoneNumber, UpdateCustomerRequest updateCustomerRequest) {
        Customer customer = customerRepository
                .findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer Phone Number not found "));
        customerMapper.toCustomerPartially(updateCustomerRequest,customer);
        customer = customerRepository.save(customer);
        return customerMapper.fromCustomer(customer);
    }
    public void deleteByPhoneNumber(String phoneNumber) {
        Customer customer = customerRepository
                .findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer Phone Number not found "));
        customerRepository.delete(customer);
    }
    @Transactional
    @Override
    public void disableByPhoneNumber(String phoneNumber) {
        if (!customerRepository.isExistsByPhoneNumber(phoneNumber)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer phone number not found");
        }
        customerRepository.disableByPhoneNumber(phoneNumber);
    }


}
