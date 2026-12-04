
package com.example.demo.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.demo.Model.BankAccountEntity;
import com.example.demo.Repository.BankAccountRepository;

@Repository
public class BankAccountDAO {

    private final BankAccountRepository repository;

    public BankAccountDAO(BankAccountRepository repository) {
        this.repository = repository;
    }

    public BankAccountEntity save(BankAccountEntity account) {
        return repository.save(account);
    }

    public List<BankAccountEntity> getAll() {
        return repository.findAll();
    }

    public Optional<BankAccountEntity> getById(int id) {
        return repository.findById(id);
    }

    public void delete(int id) {
        repository.deleteById(id);
    }

    public Optional<BankAccountEntity> getByAccountNumber(
            String accountNumber) {
        return repository.findByAccountNumber(accountNumber);
    }

    public List<BankAccountEntity> getByAccountType(String accountType) {
        return repository.findByAccountTypeIgnoreCase(accountType);
    }

    public boolean accountNumberExists(String accountNumber) {
        return repository.existsByAccountNumber(accountNumber);
    }

    public boolean accountNumberExistsForOtherId(
            String accountNumber, int id) {
        return repository.existsByAccountNumberAndIdNot(accountNumber, id);
    }
}
