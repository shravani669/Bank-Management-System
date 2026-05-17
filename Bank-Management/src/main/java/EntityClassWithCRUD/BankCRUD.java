package EntityClassWithCRUD;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

import Resources.Resources;

public class BankCRUD {

	static Scanner sc = new Scanner(System.in);
    static EntityManager em = Resources.getEm();
    static EntityTransaction et = Resources.getEt();

    public static void insert() {
        et.begin();

        Bank b = new Bank();

        System.out.println("Enter bank name:");
        b.setName(sc.next());

        System.out.println("Enter code:");
        b.setCode(sc.next());

        System.out.println("Enter address:");
        b.setAddress(sc.next());

        em.persist(b);
        et.commit();

        System.out.println("Bank created");
    }

    public static void view() {
        Query q=em.createQuery("select b from Bank b");
		List<Bank> list=q.getResultList();

        for (Bank b : list) {
            System.out.println(b.getName() + "\n" + b.getCode()+"\n"+b.getAddress());
        }
    }

    public static void update() {
        System.out.println("Enter bank name:");
        Bank b = em.find(Bank.class, sc.next());

        if (b != null) {
            et.begin();

            System.out.println("Enter new code:");
            b.setName(sc.next());
            
            System.out.println("Enter new address:");
            b.setName(sc.next());

            et.commit();
            System.out.println("Bank updated");
        } else {
            System.out.println("Bank not found");
        }
    }

    public static void delete() {
        System.out.println("Enter bank name:");
        Bank b = em.find(Bank.class, sc.next());

        if (b != null) {
            et.begin();
            em.remove(b);
            et.commit();
            System.out.println("Bank deleted");
        } else {
            System.out.println("Bank not found");
        }
    }
}
