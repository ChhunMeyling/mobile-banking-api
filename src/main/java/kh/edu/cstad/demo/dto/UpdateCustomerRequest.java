package kh.edu.cstad.demo.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdateCustomerRequest(

        String fullName,
        String gender,
        String remark
) {
}
