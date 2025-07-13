package kh.edu.cstad.demo.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateCustomerRequest(
        @NotBlank(message = "Full name is required")
        String fullName,

        @NotBlank(message = "Gender is required")
        String gender,
        String email,
        @NotBlank(message = "phoneNumber is required")
        String phoneNumber ,

        String Remark

) {
}
