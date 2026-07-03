package com.sbi.sbibank.service;

import com.sbi.sbibank.dto.CreateAccountRequest;
import com.sbi.sbibank.dto.TransferRequest;
import com.sbi.sbibank.entity.Account;

public interface TransferService {
    public Account createAccount(CreateAccountRequest request) ;
    public Account getAccount(Long id);
    public void transfer(TransferRequest request);

}
