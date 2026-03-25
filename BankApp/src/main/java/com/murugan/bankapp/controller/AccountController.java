package com.murugan.bankapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.murugan.bankapp.model.Account;
import com.murugan.bankapp.service.AccountService;

@RestController
@RequestMapping("/account")
public class AccountController {

    @Autowired
    private AccountService service;

    @PostMapping
    public Account create(@RequestBody Account acc) {
        return service.createAccount(acc);
    }
    @PostMapping("/bulk")
    public List<Account> createBulk(@RequestBody List<Account> list) {
        return service.saveAll(list);
    }

    @GetMapping
    public List<Account> getAll() {
        return service.getAllAccounts();
    }

    @PutMapping("/deposit/{id}")
    public Account deposit(@PathVariable Long id, @RequestParam double amount) {
        return service.deposit(id, amount);
    }

    @PutMapping("/withdraw/{id}")
    public Account withdraw(@PathVariable Long id, @RequestParam double amount) {
        return service.withdraw(id, amount);
    }
}