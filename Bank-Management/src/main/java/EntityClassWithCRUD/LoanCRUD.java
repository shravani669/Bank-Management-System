package EntityClassWithCRUD;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import Resources.Resources;

public class LoanCRUD {

	 static Scanner sc = new Scanner(System.in);
	 static EntityManager em = Resources.getEm();
	 static EntityTransaction et = Resources.getEt();

	    public static void insert() {
	        et.begin();

	        System.out.println("Enter branch id:");
	        Branch b = em.find(Branch.class, sc.nextInt());

	        if (b == null) {
	            System.out.println("Branch not found");
	            return;
	        }

	        System.out.println("Enter customer id:");
	        Customer c = em.find(Customer.class, sc.nextInt());

	        if (c == null) {
	            System.out.println("Customer not found");
	            return;
	        }

	        Loan l = new Loan();

	        System.out.println("Enter loan id:");
	        l.setId(sc.nextInt());

	        System.out.println("Enter loan type:");
	        l.setLoanType(sc.next());

	        System.out.println("Enter amount:");
	        l.setAmount(sc.nextDouble());

	        l.setBranch(b);

	        List<Customer> list = new ArrayList<>();
	        list.add(c);
	        l.setCustomers(list);

	        c.getLoans().add(l);

	        em.persist(l);
	        et.commit();

	        System.out.println("Loan created");
	    }

	    public static void view() {
	        List<Loan> list = em.createQuery("select l from Loan l", Loan.class).getResultList();

	        for (Loan l : list) {
	            System.out.println(l.getId() + "\n" + l.getLoanType());
	        }
	    }

	    public static void update() {
	        System.out.println("Enter loan id:");
	        Loan l = em.find(Loan.class, sc.nextInt());

	        if (l != null) {
	            et.begin();

	            System.out.println("Enter new amount:");
	            l.setAmount(sc.nextDouble());

	            et.commit();
	            System.out.println("Loan updated");
	        } else {
	            System.out.println("Loan not found");
	        }
	    }

	    public static void delete() {
	        System.out.println("Enter loan id:");
	        Loan l = em.find(Loan.class, sc.nextInt());

	        if (l != null) {
	            et.begin();
	            em.remove(l);
	            et.commit();
	            System.out.println("Loan deleted");
	        } else {
	            System.out.println("Loan not found");
	        }
	    }
}
