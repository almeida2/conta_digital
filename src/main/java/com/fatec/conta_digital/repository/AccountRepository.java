package com.fatec.conta_digital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fatec.conta_digital.model.Account;

public interface AccountRepository extends JpaRepository<Account, String> {
}
