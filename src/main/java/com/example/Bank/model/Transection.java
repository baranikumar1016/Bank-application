package com.example.Bank.model;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="transection", schema = "bankdb")
@JsonPropertyOrder({"id","amount","type","transectiontime"})
public class Transection {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
	private long id;
    private Double amount;
    private String type;
    private LocalDateTime transectiontime;
    
    public Transection(){
        this.transectiontime=LocalDateTime.now();
    }
    
    @ManyToOne
    @JoinColumn(name="account_id")
    @JsonIgnore
    private Account account;
    
    //getters && setters 
	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public Account getAccount() {
		return account;
	}

	public void setAccount(Account account) {
		this.account = account;
	}

	public LocalDateTime getTransectiontime() {
		return transectiontime;
	}

	public void setTransectiontime(LocalDateTime transectiontime) {
		this.transectiontime = transectiontime;
	}
    
    //getters && setters
    
    
    
    
}
