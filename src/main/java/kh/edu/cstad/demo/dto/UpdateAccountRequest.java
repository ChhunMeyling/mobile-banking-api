package kh.edu.cstad.demo.dto;

import java.math.BigDecimal;

public record UpdateAccountRequest(
        String actCurrency,
        String typeName
) {
}
