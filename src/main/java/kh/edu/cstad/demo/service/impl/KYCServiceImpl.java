package kh.edu.cstad.demo.service.impl;

import kh.edu.cstad.demo.domain.Customer;
import kh.edu.cstad.demo.domain.KYC;
import kh.edu.cstad.demo.dto.KYCResponse;
import kh.edu.cstad.demo.repository.CustomerRepository;
import kh.edu.cstad.demo.service.KYCService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
@Service
@RequiredArgsConstructor
@Slf4j
public class KYCServiceImpl implements KYCService {
    private final CustomerRepository customerRepository;

    @Override
    public void verifyKYC(String phoneNumber) {

        Customer customer = customerRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer Phone Number not found "));


        if(customer.getKyc() == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Kyc not found");
        }
        customer.getKyc().setIsVerified(true);
        customerRepository.save(customer);

    }

    @Override
    public KYCResponse getCustomerVerified(String phoneNumber) {
        Customer customer = customerRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer Phone Number not found"));

        KYC kyc = customer.getKyc();
        if (kyc == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "KYC not found");
        }

        return new KYCResponse(kyc.getNationalCardId(), kyc.getIsVerified(), kyc.getIsDeleted());
    }




}
