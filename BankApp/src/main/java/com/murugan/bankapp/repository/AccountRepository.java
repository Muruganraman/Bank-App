package com.murugan.bankapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.murugan.bankapp.model.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {
}