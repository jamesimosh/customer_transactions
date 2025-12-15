package com.example.customer_transactions;

import com.example.customer_transactions.entity.Account;
import com.example.customer_transactions.entity.Customer;
import com.example.customer_transactions.repositories.AccountRepository;
import com.example.customer_transactions.repositories.TransactionRepository;
import com.example.customer_transactions.services.TransactionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TransactionServiceTest {

    @InjectMocks
    private TransactionService service;

    @Mock
    private AccountRepository accountRepository;

    @Mock
    private TransactionRepository transactionRepository;

    private Account account;
    private Customer customer;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);

        customer = Customer.builder()
                .id(1)
                .name("John Doe")
                .pin(encoder.encode("1234"))
                .build();

        account = Account.builder()
                .accountNumber("ACC001")
                .balance(1000.0)
                .customer(customer)
                .build();
    }

    @Test
    void deposit_success() {
        when(accountRepository.findByAccountNumberForUpdate("ACC001"))
                .thenReturn(Optional.of(account));

        service.deposit("ACC001", 500.0, "SYSTEM", "1234");

        assertEquals(1500.0, account.getBalance());
        verify(transactionRepository, times(1)).save(any());
    }

    @Test
    void withdraw_success() {
        when(accountRepository.findByAccountNumberForUpdate("ACC001"))
                .thenReturn(Optional.of(account));

        service.withdraw("ACC001", 200.0, "SYSTEM", "1234");

        assertEquals(800.0, account.getBalance());
        verify(transactionRepository).save(any());
    }

    @Test
    void withdraw_insufficient_funds() {
        when(accountRepository.findByAccountNumberForUpdate("ACC001"))
                .thenReturn(Optional.of(account));

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> service.withdraw("ACC001", 2000.0, "SYSTEM", "1234"));

        assertEquals("Insufficient funds", ex.getMessage());
    }

    @Test
    void invalid_pin_rejected() {
        when(accountRepository.findByAccountNumberForUpdate("ACC001"))
                .thenReturn(Optional.of(account));

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> service.deposit("ACC001", 100.0, "SYSTEM", "0000"));

        assertEquals("Invalid PIN", ex.getMessage());
    }

    @Test
    void transfer_success() {
        Account target = Account.builder()
                .accountNumber("ACC002")
                .balance(500.0)
                .customer(customer)
                .build();

        when(accountRepository.findByAccountNumberForUpdate("ACC001"))
                .thenReturn(Optional.of(account));

        when(accountRepository.findByAccountNumberForUpdate("ACC002"))
                .thenReturn(Optional.of(target));

        service.transfer("ACC001", "ACC002", 300.0, "SYSTEM", "1234");

        assertEquals(700.0, account.getBalance());
        assertEquals(800.0, target.getBalance());

        verify(transactionRepository).save(any());
    }
}
