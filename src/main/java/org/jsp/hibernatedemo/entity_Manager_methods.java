package org.jsp.hibernatedemo;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.NoResultException;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class entity_Manager_methods {

	public static void main(String[] args) {
		EntityManagerFactory fac = Persistence.createEntityManagerFactory("dev");
		EntityManager man = fac.createEntityManager();
		
		EntityTransaction tran = man.getTransaction();
		tran.begin();
		
		// 1) persist()//save record
//		user u = new user();
//		u.setName("Gowthaman");
//		u.setEmail("pgowthaman5@gmail.com");
//		u.setPassword("Gow5$thaman");
//		u.setPhone(735884113);
//		
//		man.persist(u);
//		tran.commit();
		
		// 2)find()
//		User u = man.find(User.class,1);
//		if(u!=null) {
//			System.out.println(u.getEmail());
//		}
//		else {
//			System.out.println("no user");
//		}
		
		// 3) find and update
//		User u = man.find(User.class, 1);
//		if(u!=null) {
//			u.setName("Gowtham"); //no need to update all fields
//			
//			tran.commit();
//
//		}
//		else {
//			System.out.println("user is not update");
//		}
		
		// 4)merge()  //update or add user details
//		user u = new user();
//		u.setId(1);
//		u.setName("vel");
//		u.setEmail("velmurugan12@gmail.com");
//		u.setPassword("vel@143");
//		u.setPhone(2134567890);
//		man.merge(u);
//		tran.commit();
		
		//5) remove()
//		user u = man.find(user.class,1);
//		if(u!=null) {
//			man.remove(u);
//			tran.commit();
//		}
//		else {
//			System.out.println("invalid user");
//		}
		
		
		// 6)createQuery()
		
		//get input from user
		Scanner sc = new Scanner(System.in);
//		Long ph = sc.nextLong();
		String em = sc.next();
		String pw = sc.next();
		
		//javax.persistence.Query
		// 1)getSingleResult() using numberedParameter
//		Query q = man.createQuery("select u from user u where (u.phone=?1 and u.password=?2)and u.email=?3");
//		q.setParameter(1, ph);
//		q.setParameter(2, pw);
//		q.setParameter(3,em);
		
		// 1)getSingleResult() using NamedParameter
//		Query q = man.createQuery("select u from user u where (u.phone= : a and u.password= : b)and u.email= : c");
//		q.setParameter("a", ph);
//		q.setParameter("b", pw);
//		q.setParameter("c",em);

//		try {
//			user u = (user)q.getSingleResult();
//			System.out.println("user is verified");
//			
//		}
//		catch(NoResultException e) {
//			System.out.println("no user");
//		}
		
//		// 2)getResultList() ---> example 2
//		Query q = man.createQuery("select u.phone from user u");
//		List<Long> lu = q.getResultList();
//		if(lu.size()>0) {
//			for(Long long1 :lu) {
//				System.out.println(long1);
//			}
//		}
//		else {
//			System.out.println("no user");
//		}
		
		// 7)createNmedQuery() //Entity class---> above@Entity---> use @NamedQuery() annotation
//		Query q = man.createNamedQuery("verifyMerchant");
//		q.setParameter(1, ph);
//		q.setParameter(2, pw);
//		try {
//			user u = (user)q.getSingleResult();
//			System.out.println("user is verified");
//		}
//		catch(NoResultException e) {
//			System.out.println("not user");
//		}
		
		// 8)createNativeQuery()
//		Query q = man.createNativeQuery("select * from user_info where email=?1 and password=?2",user.class);
//		q.setParameter(1, em);
//		q.setParameter(2, pw);	 		
//		try {
//			user u = (user)q.getSingleResult();
//			System.out.println("user is verified");
//			
//		}
//		catch(NoResultException e) {
//			System.out.println("no user");
//		}
	}

}
