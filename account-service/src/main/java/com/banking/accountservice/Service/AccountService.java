package com.banking.accountservice.Service;

import com.banking.accountservice.Dto.AccountResponse;
import com.banking.accountservice.Dto.CreateAccountRequest;
import jakarta.validation.Valid;
import org.jspecify.annotations.Nullable;

import java.math.BigDecimal;

public class AccountService {
    public @Nullable AccountResponse createAccount(@Valid CreateAccountRequest request) {
    }

    public @Nullable AccountResponse getAccount(String accountNumber) {
    }

    public @Nullable BigDecimal getBalance(String accountNumber) {
    }

    public void blockAccount(String accountNumber) {
    }

    public void deductBalance(String accountNumber, BigDecimal amount) {
    }

    public void creditBalance(String accountNumber, BigDecimal amount) {
    }
}
