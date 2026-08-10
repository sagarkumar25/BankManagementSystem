package com.bms.entity;

import javax.persistence.*;
import java.util.List;

@Entity
public class Branch {
	    @Id
	    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "branch_seq")
	    @SequenceGenerator(name = "branch_seq", sequenceName = "branch_seq", allocationSize = 1)
	    private int branchId;

	    private String name;
	    private String address;

	    @ManyToOne
	    @JoinColumn(name = "bank_code")
	    private Bank bank;

	    @OneToMany(mappedBy = "branch", cascade = CascadeType.ALL)
	    private List<Account> accounts;

	    @OneToMany(mappedBy = "branch", cascade = CascadeType.ALL)
	    private List<Loan> loans;

	    // Getters and Setters
	    public int getBranchId() { return branchId; }
	    public void setBranchId(int branchId) { this.branchId = branchId; }

	    public String getName() { return name; }
	    public void setName(String name) { this.name = name; }

	    public String getAddress() { return address; }
	    public void setAddress(String address) { this.address = address; }

	    public Bank getBank() { return bank; }
	    public void setBank(Bank bank) { this.bank = bank; }

	    public List<Account> getAccounts() { return accounts; }
	    public void setAccounts(List<Account> accounts) { this.accounts = accounts; }

	    public List<Loan> getLoans() { return loans; }
	    public void setLoans(List<Loan> loans) { this.loans = loans; }
	
}
