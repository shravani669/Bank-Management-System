package Resources;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Resources {

	public static EntityManagerFactory emf=Persistence.createEntityManagerFactory("hibernate");
		
	public static EntityManager em=emf.createEntityManager();
	
	public static EntityTransaction et=em.getTransaction();

	
	public static EntityManager getEm() {
		return em;
	}

	public static EntityTransaction getEt() {
		return et;
	}

	

	
	
	
	
	
	
}

