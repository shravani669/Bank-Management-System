package EntityClassWithCRUD;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

import Resources.Resources;

public class AccountCRUD {

	static Scanner sc=new Scanner(System.in);
	static EntityManager em=Resources.getEm();
	static EntityTransaction et=Resources.getEt();
	
	public static void insert() {
		et.begin();
		
		System.out.println("Enter branch id: ");
		Branch b=em.find(Branch.class, sc.nextInt());
		
		System.out.println("Enter customer id: ");
		Customer c=em.find(Customer.class, sc.nextInt());
		
		Account a=new Account();
		
		System.out.println("Enter account no:");
		a.setAccount_no(sc.nextInt());
		
		System.out.println("Enter account type:");
		a.setAcc_type(sc.next());
		
		System.out.println("Enter balance:");
		a.setBalance(sc.nextDouble());
		
		a.setBranch(b);
		
		List<Customer> list=new ArrayList<>();
		list.add(c);
		a.setCustomers(list);
		
		em.persist(a);
		
		et.commit();
		
		
		System.out.println("Account crated");
	}
	
	public static void view() {
		Query q=em.createQuery("select a from Account a");
		List<Account> list=q.getResultList();
		
		for(Account a:list) {
			System.out.println(a.getAccount_no()+"\n"+a.getAcc_type()+"\n"+a.getBalance());
		}
		
		
	}
	
	public static void update() {
		et.begin();
		System.out.println("Enter account no:");
		Account a=em.find(Account.class, sc.nextInt());
		
		if(a!=null) {
			System.out.println("Enter new type:");
			a.setAcc_type(sc.next());
			
			System.out.println("Enter new balance:");
			a.setBalance(sc.nextDouble());
			
			System.out.println("Account updated");
		}
		else {
			System.out.println("Account not found");
		}
		
		et.commit();
		
	}
	
	public static void delete() {
		et.begin();
		System.out.println("Enter account no:");
		Account a=em.find(Account.class, sc.nextInt());
		
		if(a!=null) {
			em.remove(a);
			System.out.println("Account deleted");
		}
		else {
			System.out.println("Account not found");
		}
		
		et.commit();
		
	}
}
