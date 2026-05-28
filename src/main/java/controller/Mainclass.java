// hibernate project code practiced by me 
package controller;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Mainclass {
	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		MyFamily mf1=new MyFamily();
		mf1.setMf_age(80);
		mf1.setMf_name("Tata");
		
		MyFamily mf2=new MyFamily();
		mf2.setMf_age(78);
		mf2.setMf_name("Ajji");
		
		Members m1=new Members();
		m1.setM_age(22);
		m1.setM_name("Sharan");
		
		Members m2=new Members();
		m2.setM_age(24);
		m2.setM_name("Basava");
		
		Members m3=new Members();
		m3.setM_age(38);
		m3.setM_name("Siddu");
		
		Members m4=new Members();
		m4.setM_age(40);
		m4.setM_name("K Basava");
		
		Members m5=new Members();
		m5.setM_age(38);
		m5.setM_name("Aunty");
		
		
		List<Members> l1=new ArrayList<Members>();
		l1.add(m1);
		l1.add(m2);
		l1.add(m3);
		l1.add(m4);
		l1.add(m5);
	mf1.setL1(l1);
		
		et.begin();
		em.persist(m1);
		em.persist(m2);
		em.persist(m3);
		em.persist(m4);
		em.persist(m5);
		em.persist(mf1);
		em.persist(mf1);
		et.commit();
		
		System.out.println("Family memebers data inserted successfully...");
		
	}


}
