package com.sbi.sbibank.controller;

import com.sbi.sbibank.dto.CreateAccountRequest;
import com.sbi.sbibank.dto.TransferRequest;
import com.sbi.sbibank.entity.Account;
import com.sbi.sbibank.service.TransferService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
@RequestMapping("/account")
public class AccountController {

    private TransferService transferService;

    @PostMapping
    public ResponseEntity<Account> createAccount(@RequestBody CreateAccountRequest createAccountRequest){

        return ResponseEntity.ok(transferService.createAccount(createAccountRequest));

    }
    @GetMapping("/{id}")
    public ResponseEntity<Account> getAccount(@PathVariable Long id){

        return ResponseEntity.ok(transferService.getAccount(id));

    }
    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(@RequestBody TransferRequest request){

        transferService.transfer(request);
        return ResponseEntity.ok("Transfer Successful");

    }
}
