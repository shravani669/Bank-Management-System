package EntityClassWithCRUD;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import Resources.Resources;

public class BranchCRUD {

	 static Scanner sc = new Scanner(System.in);
	 static EntityManager em = Resources.getEm();
	 static EntityTransaction et = Resources.getEt();

	    public static void insert() {
	        et.begin();

	        System.out.println("Enter bank id:");
	        Bank bank = em.find(Bank.class, sc.next());

	        if (bank == null) {
	            System.out.println("Bank not found");
	            return;
	        }

	        Branch br = new Branch();

	        System.out.println("Enter branch id:");
	        br.setBranchId(sc.nextInt());

	        System.out.println("Enter name:");
	        br.setName(sc.next());

	        System.out.println("Enter address:");
	        br.setAddress(sc.next());

	        br.setBank(bank);

	        em.persist(br);
	        et.commit();

	        System.out.println("Branch created");
	    }

	    public static void view() {
	        List<Branch> list = em.createQuery("select b from Branch b", Branch.class).getResultList();

	        for (Branch b : list) {
	            System.out.println(b.getBranchId() + "\n" + b.getName()+"\n"+b.getAddress());
	        }
	    }

	    public static void update() {
	        System.out.println("Enter branch id:");
	        Branch b = em.find(Branch.class, sc.nextInt());

	        if (b != null) {
	            et.begin();

	            System.out.println("Enter new name:");
	            b.setName(sc.next());

	            et.commit();
	            System.out.println("Branch updated");
	        } else {
	            System.out.println("Branch not found");
	        }
	    }

	    public static void delete() {
	        System.out.println("Enter branch id:");
	        Branch b = em.find(Branch.class, sc.nextInt());

	        if (b != null) {
	            et.begin();
	            em.remove(b);
	            et.commit();
	            System.out.println("Branch deleted");
	        } else {
	            System.out.println("Branch not found");
	        }
	    }
}
