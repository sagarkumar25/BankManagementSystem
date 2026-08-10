package com.bms.entity;

import javax.persistence.*;
import java.util.List;

@Entity
public class Loan {

	    @Id
	    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "loan_seq")
	    @SequenceGenerator(name = "loan_seq", sequenceName = "loan_seq", allocationSize = 1)
	    private int loanId;

	    private String loanType;
	    private double amount;

	    @ManyToOne
	    @JoinColumn(name = "branch_id")
	    private Branch branch;

	    @ManyToMany
	    @JoinTable(
	        name = "customer_loan",
	        joinColumns = @JoinColumn(name = "loan_id"),
	        inverseJoinColumns = @JoinColumn(name = "cust_id")
	    )
	    private List<Customer> customers;

	    // Getters and Setters
	    public int getLoanId() { return loanId; }
	    public void setLoanId(int loanId) { this.loanId = loanId; }

	    public String getLoanType() { return loanType; }
	    public void setLoanType(String loanType) { this.loanType = loanType; }

	    public double getAmount() { return amount; }
	    public void setAmount(double amount) { this.amount = amount; }

	    public Branch getBranch() { return branch; }
	    public void setBranch(Branch branch) { this.branch = branch; }

	    public List<Customer> getCustomers() { return customers; }
	    public void setCustomers(List<Customer> customers) { this.customers = customers; }
	
}
