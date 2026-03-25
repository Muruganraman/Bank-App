package com.murugan.bankapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.murugan.bankapp.model.Account;
import com.murugan.bankapp.repository.AccountRepository;

@Service
public class AccountService {

    @Autowired
    private AccountRepository repo;

    public Account createAccount(Account acc) {
        acc.setBalance(0.0);
        return repo.save(acc);
    }

    public List<Account> getAllAccounts() {
        return repo.findAll();
    }

    public Account deposit(Long id, double amount) {
        Account acc = repo.findById(id).orElseThrow();
        acc.setBalance(acc.getBalance() + amount);
        return repo.save(acc);
    }

    public Account withdraw(Long id, double amount) {
        Account acc = repo.findById(id).orElseThrow();

        if (acc.getBalance() < amount) {
            throw new RuntimeException("Insufficient Balance");
        }

        acc.setBalance(acc.getBalance() - amount);
        return repo.save(acc);
    }
    public List<Account> saveAll(List<Account> list) {
        return repo.saveAll(list);
    }
}