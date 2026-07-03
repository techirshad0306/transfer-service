package com.sbi.sbibank.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
@Entity
@Table(name = "accounts")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String currency;

    private BigDecimal balance;

    public Account() {}

    public Account(String currency, BigDecimal balance) {
        this.currency = currency;
        this.balance = balance;
    }

}
