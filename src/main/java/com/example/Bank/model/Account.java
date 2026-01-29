package com.example.Bank.model;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "accounts",schema = "bankdb")
public class Account {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Column(unique = true, nullable = false)
	private String accountnumber;
	@Column(nullable = false)
	private String holdername;

	private double balance;
	
	private LocalDateTime createdAt;
	
	public Account() {
		this.balance=0.0;
		this.createdAt=LocalDateTime.now();
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getAccountnumber() {
		return accountnumber;
	}

	public void setAccountnumber(String accountnumber) {
		this.accountnumber = accountnumber;
	}

	public String getHoldername() {
		return holdername;
	}

	public void setHoldername(String holdernamae) {
		this.holdername = holdernamae;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	
     @OneToMany(mappedBy = "account" , cascade = CascadeType.ALL)
     private List<Transection> transections;

	 public List<Transection> getTransections() {
		 return transections;
	 }

	 public void setTransections(List<Transection> transections) {
		 this.transections = transections;
	 }
}



