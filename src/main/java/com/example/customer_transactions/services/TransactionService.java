package com.example.customer_transactions.services;

import com.example.customer_transactions.entity.Account;
import com.example.customer_transactions.entity.Transaction;
import com.example.customer_transactions.repositories.AccountRepository;
import com.example.customer_transactions.repositories.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final AccountRepository accountRepo;
    private final TransactionRepository transactionRepo;

    @Transactional
    public void deposit(String accountNumber, Double amount, String user) {

        Account account = accountRepo.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        account.setBalance(account.getBalance() + amount);
        account.setUpdateAt(LocalDateTime.now());

        Transaction tx = Transaction.builder()
                .customer(account.getCustomer())
                .amount(amount)
                .serviceTerminal("DEPOSIT")
                .initiatedBy(user)
                .createdAt(LocalDateTime.now())
                .moreDetails("{\"account\":\"" + accountNumber + "\"}")
                .build();

        transactionRepo.save(tx);
    }

    @Transactional
    public void withdraw(String accountNumber, Double amount, String user) {

        Account account = accountRepo.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient funds");
        }

        account.setBalance(account.getBalance() - amount);
        account.setUpdateAt(LocalDateTime.now());

        Transaction tx = Transaction.builder()
                .customer(account.getCustomer())
                .amount(amount)
                .serviceTerminal("WITHDRAW")
                .initiatedBy(user)
                .createdAt(LocalDateTime.now())
                .moreDetails("{\"account\":\"" + accountNumber + "\"}")
                .build();

        transactionRepo.save(tx);
    }

    @Transactional
    public void transfer(String fromAcc, String toAcc, Double amount, String user) {

        Account source = accountRepo.findByAccountNumber(fromAcc)
                .orElseThrow(() -> new RuntimeException("Source account not found"));

        Account target = accountRepo.findByAccountNumber(toAcc)
                .orElseThrow(() -> new RuntimeException("Target account not found"));

        if (source.getBalance() < amount) {
            throw new RuntimeException("Insufficient funds");
        }

        source.setBalance(source.getBalance() - amount);
        target.setBalance(target.getBalance() + amount);

        source.setUpdateAt(LocalDateTime.now());
        target.setUpdateAt(LocalDateTime.now());

        Transaction tx = Transaction.builder()
                .customer(source.getCustomer())
                .amount(amount)
                .serviceTerminal("TRANSFER")
                .initiatedBy(user)
                .createdAt(LocalDateTime.now())
                .moreDetails("{\"from\":\"" + fromAcc + "\",\"to\":\"" + toAcc + "\"}")
                .build();

        transactionRepo.save(tx);
    }
}