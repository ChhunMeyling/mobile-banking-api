package kh.edu.cstad.demo.controller;

import kh.edu.cstad.demo.domain.KYC;
import kh.edu.cstad.demo.dto.KYCResponse;
import kh.edu.cstad.demo.service.CustomerService;
import kh.edu.cstad.demo.service.KYCService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/kycs")
@RequiredArgsConstructor
public class KYCController {
    private final CustomerService customerService;
    private final KYCService kycService;

    @PutMapping("/{phoneNumber}/verify")
    public void verifyKYC(@PathVariable String phoneNumber) {
         kycService.verifyKYC(phoneNumber);
//

    }
    @GetMapping("/{phoneNumber}")
    public KYCResponse getKYC(@PathVariable String phoneNumber) {
        return kycService.getCustomerVerified(phoneNumber);
    }
}
