package com.example.Bank.service;

import java.util.List;
import java.util.Optional;

import javax.management.RuntimeErrorException;

import org.springframework.stereotype.Service;

import com.example.Bank.model.Account;
import com.example.Bank.model.Transection;
import com.example.Bank.reposetory.AccountsReposetory;

import jakarta.transaction.Transaction;

@Service
public class AccountService {

	final AccountsReposetory repo;

	AccountService(AccountsReposetory repo) {
		this.repo = repo;

	}

	public Account CreateAccount(Account account) {      //for create the new account 
		return repo.save(account);

	}

	public List<Account> getAll() {                     //for show all accounts
		return repo.findAll();

	}

	public Account Deposit(String accountnumber ,Double amount) {             //for deposit the money
		 Optional<Account> optionalAccount = repo.findByAccountnumber(accountnumber);

		if (optionalAccount.isEmpty()) {
			throw new RuntimeException("Account not found !!");
		}

		Account account = optionalAccount.get();
		account.setBalance(account.getBalance() + amount);
		
		Transection tnx = new Transection();
		tnx.setAmount(amount);
		tnx.setType("Credited");
		tnx.setAccount(account);
		
		account.getTransections().add(tnx);
		
		return repo.save(account);
	}
	
	public Account withdaw(String accountnumber ,double amount) {      //for balance checking 
		
		 Optional<Account> optionalAccount = repo.findByAccountnumber(accountnumber);
		 
		 if(optionalAccount.isEmpty()) {
			 throw new RuntimeException("Account not Found !!");
		 }
		 Account account = optionalAccount.get();
		 
		 if(amount<=0) {
			 throw new RuntimeException("Invalid amount !!");
		 }
		 
		 if(account.getBalance()<amount) {
			 throw new RuntimeException("insufficiant Balance !!");
		 }
		 account.setBalance(account.getBalance()-amount);
		 Transection tnx = new Transection();
			tnx.setAmount(amount);
			tnx.setType("Debited");
			tnx.setAccount(account);
			
			account.getTransections().add(tnx);
			
		return repo.save(account);
		
	}
	
	public double Showbalance(String accountnumber ) {
		
		Optional<Account> optaccount = repo.findByAccountnumber(accountnumber);
		
		if(optaccount.isEmpty()) {
			throw new RuntimeException("Account not found !!");
		}
         Account account = optaccount.get();
		return account.getBalance();
		
	}
	
	public List<Transection> getTransectionhistory(String accountnumber) {
		Optional<Account> optaccount = repo.findByAccountnumber(accountnumber);
		if(optaccount.isEmpty()) {
			throw new RuntimeException("Account not found !!");
		}
		Account account = optaccount.get();
		return account.getTransections();
	}
	
	
	
	
	
}
