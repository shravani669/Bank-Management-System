package EntityClassWithCRUD;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import Resources.Resources;

public class CustomerCRUD {

	 static Scanner sc = new Scanner(System.in);
	    static EntityManager em = Resources.getEm();
	    static EntityTransaction et = Resources.getEt();

	    public static void insert() {
	        et.begin();

	        Customer c = new Customer();

	        System.out.println("Enter customer id:");
	        c.setCusId(sc.nextInt());

	        System.out.println("Enter name:");
	        c.setName(sc.next());

	        System.out.println("Enter address:");
	        c.setAddress(sc.next());

	        System.out.println("Enter phone:");
	        c.setPhone(sc.next());

	        em.persist(c);
	        et.commit();

	        System.out.println("Customer created");
	    }

	    public static void view() {
	        List<Customer> list = em.createQuery("select c from Customer c", Customer.class).getResultList();

	        for (Customer c : list) {
	            System.out.println(c.getCusId() + "\n" + c.getName());
	        }
	    }

	    public static void update() {
	        System.out.println("Enter customer id:");
	        Customer c = em.find(Customer.class, sc.nextInt());

	        if (c != null) {
	            et.begin();

	            System.out.println("Enter new name:");
	            c.setName(sc.next());

	            et.commit();
	            System.out.println("Customer updated");
	        } else {
	            System.out.println("Customer not found");
	        }
	    }

	    public static void delete() {
	        System.out.println("Enter customer id:");
	        Customer c = em.find(Customer.class, sc.nextInt());

	        if (c != null) {
	            et.begin();
	            em.remove(c);
	            et.commit();
	            System.out.println("Customer deleted");
	        } else {
	            System.out.println("Customer not found");
	        }
	    }
}
