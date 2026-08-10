package com.bms.entity;

import javax.persistence.*;
import java.util.List;

@Entity
public class Account {
	    @Id
	    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "acc_seq")
	    @SequenceGenerator(name = "acc_seq", sequenceName = "acc_seq", allocationSize = 1)
	    @Column(unique = true)
	    private int accountNo;

	    private String accType;
	    private double balance;

	    @ManyToOne
	    @JoinColumn(name = "branch_id")
	    private Branch branch;

	    @ManyToMany
	    @JoinTable(
	        name = "customer_account",
	        joinColumns = @JoinColumn(name = "account_no"),
	        inverseJoinColumns = @JoinColumn(name = "cust_id")
	    )
	    private List<Customer> customers;

	    // Getters and Setters
	    public int getAccountNo() { return accountNo; }
	    public void setAccountNo(int accountNo) { this.accountNo = accountNo; }

	    public String getAccType() { return accType; }
	    public void setAccType(String accType) { this.accType = accType; }

	    public double getBalance() { return balance; }
	    public void setBalance(double balance) { this.balance = balance; }

	    public Branch getBranch() { return branch; }
	    public void setBranch(Branch branch) { this.branch = branch; }

	    public List<Customer> getCustomers() { return customers; }
	    public void setCustomers(List<Customer> customers) { this.customers = customers; }
	
}
