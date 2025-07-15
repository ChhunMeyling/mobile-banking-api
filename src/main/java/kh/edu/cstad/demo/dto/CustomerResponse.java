package kh.edu.cstad.demo.dto;

import lombok.Builder;

@Builder
public record CustomerResponse(
        String fullName,
        String gender ,
        String email,
        String remark,
        String segment,
        boolean verify

) {
}
