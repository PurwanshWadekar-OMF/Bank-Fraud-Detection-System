package com.banking.accountservice.Controller;

import com.banking.accountservice.Dto.AccountResponse;
import com.banking.accountservice.Dto.CreateAccountRequest;
import com.banking.accountservice.Service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/v1/accounts")
@Slf4j
@RequiredArgsConstructor
public class AccountController {
     private final AccountService accountService;

     @PostMapping
     public ResponseEntity<AccountResponse> createAccount(@Valid @RequestBody CreateAccountRequest request){
         return ResponseEntity.status(HttpStatus.CREATED).body(accountService.createAccount(request));
     }

     @GetMapping("/{accountNumber}")
     public ResponseEntity<AccountResponse> getAccount(@PathVariable String accountNumber){
         return ResponseEntity.ok(accountService.getAccount(accountNumber));
     }

     @GetMapping("/{accountNumber}/balance")
     public ResponseEntity<BigDecimal> getBalance(@PathVariable String accountNumber){
         return ResponseEntity.ok(accountService.getBalance(accountNumber));
     }

     @PutMapping("/{accountNumber}/block")
     public ResponseEntity<String> blockAccount(@PathVariable String accountNumber){
         accountService.blockAccount(accountNumber);
         return ResponseEntity.ok("Account blocked Successfully");
     }

    /*saga step 1
    called by transaction service when transfer is initiated
    */

    @PutMapping("/{accountNumber}/deduct")
    public ResponseEntity<String> deductBalance(@PathVariable String accountNumber, @RequestParam BigDecimal amount){
            accountService.deductBalance(accountNumber,amount);
            return ResponseEntity.ok("Balance Deducted Succesfully");
    }

    /*
    * saga step 4 Compensating Transaction endpoint
    * called by transaction service in two scenerios:
    * 1.Fraud detected -> refund sender(undo Step 1)
    * 2.Transaction completed -> credit receiver
    * */

    @PutMapping("/{accountNumber}/credit")
    public ResponseEntity<String> creditBalance(@PathVariable String accountNumber, @RequestParam BigDecimal amount){
        accountService.creditBalance(accountNumber, amount);
        return ResponseEntity.ok("Balance Credited Successfully");
    }

}
