package com.example.Bank.reposetory;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Bank.model.Account;

public interface AccountsReposetory extends JpaRepository<Account, Long> {

	Optional<Account> findByAccountnumber(String accountnumber); // select * from Account where accountnum=accountnum

}
