package com.sbi.sbibank.util;

public class InsufficientFundsException  extends RuntimeException {

    public InsufficientFundsException(String msg) {
        super(msg);
    }
}
