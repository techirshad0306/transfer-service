package com.sbi.sbibank.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateAccountRequest {
    private String currency;
    private BigDecimal initialBalance;
}
