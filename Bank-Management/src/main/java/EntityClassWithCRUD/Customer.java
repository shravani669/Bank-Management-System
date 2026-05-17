package EntityClassWithCRUD;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;

@Entity
public class Customer {

	@Id
	private int cusId;
	private String name;
	private String phone;
	private String address;
	
	@ManyToMany
	@JoinTable(name="customer_account",
	joinColumns=@JoinColumn(name="cust_id"),
	inverseJoinColumns=@JoinColumn(name="account_no"))
	private List<Account> accounts;
	
	@ManyToMany
	@JoinTable(name="customer_loan",
	joinColumns=@JoinColumn(name="cust_id"),
	inverseJoinColumns=@JoinColumn(name="loan_id"))
	private List<Loan> loans;

	public int getCusId() {
		return cusId;
	}

	public void setCusId(int cusId) {
		this.cusId = cusId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public List<Account> getAccounts() {
		return accounts;
	}

	public void setAccounts(List<Account> accounts) {
		this.accounts = accounts;
	}

	public List<Loan> getLoans() {
		return loans;
	}

	public void setLoans(List<Loan> loans) {
		this.loans = loans;
	}
	
	
}
