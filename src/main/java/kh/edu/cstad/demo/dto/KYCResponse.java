package kh.edu.cstad.demo.dto;

public record KYCResponse(
        String nationalCardId,
        Boolean isVerified,
        Boolean isDeleted
) {
}
