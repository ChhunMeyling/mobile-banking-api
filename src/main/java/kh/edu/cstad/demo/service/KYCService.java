package kh.edu.cstad.demo.service;

import kh.edu.cstad.demo.domain.KYC;
import kh.edu.cstad.demo.dto.KYCResponse;

public interface KYCService {
    void verifyKYC(String phoneNumber);
    KYCResponse getCustomerVerified(String phoneNumber);
}

