
package com.example.demo.Service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.DAO.BankAccountDAO;
import com.example.demo.Model.BankAccountEntity;

@Service
public class BankAccountService {

    private final BankAccountDAO dao;

    public BankAccountService(BankAccountDAO dao) {
        this.dao = dao;
    }

    private BankAccountEntity findAccount(int id) {
        return dao.getById(id).orElseThrow(() ->
                new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Account not found"));
    }

    private void validate(BankAccountEntity account) {

        if (account.getAccountHolderName() == null ||
                account.getAccountHolderName().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Account holder name is required");
        }

        if (account.getAccountNumber() == null ||
                account.getAccountNumber().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Account number is required");
        }

        if (account.getBalance() == null ||
                account.getBalance().compareTo(BigDecimal.ZERO) < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Balance cannot be negative");
        }

        if (account.getAccountStatus() == null ||
                account.getAccountStatus().isBlank()) {
            account.setAccountStatus("ACTIVE");
        }

        account.setAccountStatus(account.getAccountStatus().toUpperCase());

        if (!account.getAccountStatus().equals("ACTIVE") &&
                !account.getAccountStatus().equals("INACTIVE")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Status must be ACTIVE or INACTIVE");
        }
    }

    public BankAccountEntity addAccount(BankAccountEntity account) {
        validate(account);

        if (dao.accountNumberExists(account.getAccountNumber())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Account number already exists");
        }

        return dao.save(account);
    }

    public List<BankAccountEntity> getAll() {
        return dao.getAll();
    }

    public BankAccountEntity getById(int id) {
        return findAccount(id);
    }

    public BankAccountEntity update(
            int id, BankAccountEntity account) {

        BankAccountEntity existing = findAccount(id);

        validate(account);

        if (dao.accountNumberExistsForOtherId(
                account.getAccountNumber(), id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Account number already exists");
        }

        existing.setAccountHolderName(account.getAccountHolderName());
        existing.setAccountNumber(account.getAccountNumber());
        existing.setAccountType(account.getAccountType());
        existing.setBranchName(account.getBranchName());
        existing.setBalance(account.getBalance());
        existing.setPhoneNumber(account.getPhoneNumber());
        existing.setAccountStatus(account.getAccountStatus());

        return dao.save(existing);
    }

    public void delete(int id) {
        findAccount(id);
        dao.delete(id);
    }

    public BankAccountEntity getByAccountNumber(String accountNumber) {
        return dao.getByAccountNumber(accountNumber)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND, "Account not found"));
    }

    public List<BankAccountEntity> getByAccountType(String accountType) {
        return dao.getByAccountType(accountType);
    }

    public BankAccountEntity deposit(int id, BigDecimal amount) {

        BankAccountEntity account = findAccount(id);

        checkTransactionAllowed(account, amount);

        account.setBalance(account.getBalance().add(amount));

        return dao.save(account);
    }

    public BankAccountEntity withdraw(int id, BigDecimal amount) {

        BankAccountEntity account = findAccount(id);

        checkTransactionAllowed(account, amount);

        if (account.getBalance().compareTo(amount) < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Insufficient balance");
        }

        account.setBalance(account.getBalance().subtract(amount));

        return dao.save(account);
    }

    private void checkTransactionAllowed(
            BankAccountEntity account, BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Amount must be greater than zero");
        }

        if (!"ACTIVE".equalsIgnoreCase(account.getAccountStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Transactions are not allowed on inactive accounts");
        }
    }
}
