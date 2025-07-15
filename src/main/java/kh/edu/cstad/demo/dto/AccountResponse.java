package kh.edu.cstad.demo.dto;

import jakarta.persistence.Column;

import java.math.BigDecimal;

public record AccountResponse(
        String actNo,
        String fullName,
        String actCurrency ,
        BigDecimal balance,
        BigDecimal overLimit,
        String typeName,
        boolean isDeleted

) {
}
