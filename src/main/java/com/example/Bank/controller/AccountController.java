package com.example.Bank.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Bank.model.Account;
import com.example.Bank.model.Transection;
import com.example.Bank.service.AccountService;

@RestController
@RequestMapping("/accounts")
public class AccountController {
	
	final AccountService service;
	
	AccountController(AccountService service){
		this.service=service;
	}
	
	@GetMapping
	public List<Account> showAccounts() {
		return service.getAll();
		
		
	}
	
	@PostMapping
	public Account create(@RequestBody Account account) {
		return service.CreateAccount(account);
		
	}
	
	@PostMapping("/deposit")
	public Account deposit(@RequestParam String accountnumber, @RequestParam Double amount) {
		return service.Deposit(accountnumber, amount);
	}
	
	@PostMapping("/withdraw")
	public Account withDraw(@RequestParam String accountnumber,@RequestParam Double amount) {
		return service.withdaw(accountnumber, amount);
		
	}
	
	@GetMapping("/balance")
	public double balance(@RequestParam String accountnumber) {
		return service.Showbalance(accountnumber);
	}
	
	@PostMapping("/transections")
	public List<Transection> transection(@RequestParam String accountnumber) {
		return service.getTransectionhistory(accountnumber);
	}


}
