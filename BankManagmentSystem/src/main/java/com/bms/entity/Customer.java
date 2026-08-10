package com.bms.entity;

import javax.persistence.*;
import java.util.List;

@Entity
public class Customer {
	    @Id
	    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "cust_seq")
	    @SequenceGenerator(name = "cust_seq", sequenceName = "cust_seq", allocationSize = 1)
	    private int custId;

	    private String name;
	    private String address;
	    private String phone;

	    @ManyToMany(mappedBy = "customers")
	    private List<Account> accounts;

	    @ManyToMany(mappedBy = "customers")
	    private List<Loan> loans;

	    // Getters and Setters
	    public int getCustId() { return custId; }
	    public void setCustId(int custId) { this.custId = custId; }

	    public String getName() { return name; }
	    public void setName(String name) { this.name = name; }

	    public String getAddress() { return address; }
	    public void setAddress(String address) { this.address = address; }

	    public String getPhone() { return phone; }
	    public void setPhone(String phone) { this.phone = phone; }

	    public List<Account> getAccounts() { return accounts; }
	    public void setAccounts(List<Account> accounts) { this.accounts = accounts; }

	    public List<Loan> getLoans() { return loans; }
	    public void setLoans(List<Loan> loans) { this.loans = loans; }
	
}
