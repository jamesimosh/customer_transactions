package com.example.customer_transactions.controllers;

import com.example.customer_transactions.services.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService service;

    @PostMapping("/deposit")
    public String deposit(@RequestParam String account,
                          @RequestParam Double amount,
                          @RequestParam String user) {
        service.deposit(account, amount, user);
        return "Deposit successful";
    }

    @PostMapping("/withdraw")
    public String withdraw(@RequestParam String account,
                           @RequestParam Double amount,
                           @RequestParam String user) {
        service.withdraw(account, amount, user);
        return "Withdraw successful";
    }

    @PostMapping("/transfer")
    public String transfer(@RequestParam String from,
                           @RequestParam String to,
                           @RequestParam Double amount,
                           @RequestParam String user) {
        service.transfer(from, to, amount, user);
        return "Transfer successful";
    }
}