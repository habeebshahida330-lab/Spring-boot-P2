
package com.example.demo.Controller;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

import com.example.demo.Model.BankAccountEntity;
import com.example.demo.Service.BankAccountService;

@RestController
@RequestMapping("/api/accounts")
public class BankAccountController {

    private final BankAccountService service;

    public BankAccountController(BankAccountService service) {
        this.service = service;
    }

    // Create account
    @PostMapping
    public BankAccountEntity addAccount(
            @RequestBody BankAccountEntity account) {
        return service.addAccount(account);
    }

    // Get all accounts
    @GetMapping
    public List<BankAccountEntity> getAll() {
        return service.getAll();
    }

    // Get account by ID
    @GetMapping("/{id}")
    public BankAccountEntity getById(@PathVariable int id) {
        return service.getById(id);
    }

    // Update account
    @PutMapping("/{id}")
    public BankAccountEntity update(
            @PathVariable int id,
            @RequestBody BankAccountEntity account) {
        return service.update(id, account);
    }

    // Delete account
    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "Account deleted successfully";
    }

    // Search by account number
    @GetMapping("/number/{accountNumber}")
    public BankAccountEntity getByAccountNumber(
            @PathVariable String accountNumber) {
        return service.getByAccountNumber(accountNumber);
    }

    // Search by account type
    @GetMapping("/type/{accountType}")
    public List<BankAccountEntity> getByAccountType(
            @PathVariable String accountType) {
        return service.getByAccountType(accountType);
    }

    // Deposit money
    @PutMapping("/{id}/deposit")
    public BankAccountEntity deposit(
            @PathVariable int id,
            @RequestBody Map<String, BigDecimal> request) {
        return service.deposit(id, request.get("amount"));
    }

    // Withdraw money
    @PutMapping("/{id}/withdraw")
    public BankAccountEntity withdraw(
            @PathVariable int id,
            @RequestBody Map<String, BigDecimal> request) {
        return service.withdraw(id, request.get("amount"));
    }
}
