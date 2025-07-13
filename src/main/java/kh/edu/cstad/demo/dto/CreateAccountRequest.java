package kh.edu.cstad.demo.dto;

import lombok.Data;

import java.math.BigDecimal;

public record CreateAccountRequest(
        String phoneNumber,
        String actCurrency,
        BigDecimal balance,
        String typeName


) {
}
