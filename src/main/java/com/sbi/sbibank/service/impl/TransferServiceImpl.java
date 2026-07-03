package com.sbi.sbibank.service.impl;

import com.sbi.sbibank.dto.CreateAccountRequest;
import com.sbi.sbibank.dto.TransferRequest;
import com.sbi.sbibank.entity.Account;
import com.sbi.sbibank.repository.AccountRepository;
import com.sbi.sbibank.service.TransferService;
import com.sbi.sbibank.util.AccountNotFoundException;
import com.sbi.sbibank.util.InsufficientFundsException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class TransferServiceImpl implements TransferService {

    private final AccountRepository repository;

    public TransferServiceImpl(AccountRepository repository) {
        this.repository = repository;
    }

    @Override
    public Account createAccount(CreateAccountRequest request) {

        Account account = new Account(request.getCurrency(),request.getInitialBalance());

        return repository.save(account);
    }

    @Override
    public Account getAccount(Long id) {

        return repository.findById(id).orElseThrow(() -> new AccountNotFoundException("Account Not Found"));
    }

    @Override
    @Transactional
    public void transfer(TransferRequest request) {

        if(request.getSourceAccountId().equals(request.getTargetAccountId())){
            throw  new IllegalArgumentException("Same account transfer");

        }
        Account source =
                getAccount(request.getSourceAccountId());

        Account target =
                getAccount(request.getTargetAccountId());

        if (!source.getCurrency()
                .equals(target.getCurrency())) {

            throw new IllegalArgumentException(
                    "Currency mismatch");
        }

        BigDecimal amount = request.getAmount();

        if (source.getBalance()
                .compareTo(amount) < 0) {

            throw new InsufficientFundsException(
                    "INSUFFICIENT_FUNDS");
        }

        source.setBalance(
                source.getBalance().subtract(amount));

        target.setBalance(
                target.getBalance().add(amount));

        repository.save(source);
        repository.save(target);
    }

}
