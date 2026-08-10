package com.bms.entity;

import java.util.List;

import javax.persistence.*;

@Entity
public class Bank {
	    @Id
	    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "bank_seq")
	    @SequenceGenerator(name = "bank_seq", sequenceName = "bank_seq", allocationSize = 1)
	    private int bankCode;

	    private String name;
	    private String address;

	    @OneToMany(mappedBy = "bank", cascade = CascadeType.ALL)
	    private List<Branch> branches;

	    // Getters and Setters
	    public int getBankCode() { return bankCode; }
	    public void setBankCode(int bankCode) { this.bankCode = bankCode; }

	    public String getName() { return name; }
	    public void setName(String name) { this.name = name; }

	    public String getAddress() { return address; }
	    public void setAddress(String address) { this.address = address; }

	    public List<Branch> getBranches() { return branches; }
	    public void setBranches(List<Branch> branches) { this.branches = branches; }
	
}
