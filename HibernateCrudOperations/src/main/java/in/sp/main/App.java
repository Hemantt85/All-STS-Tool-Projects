package in.sp.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import in.sp.entities.User;

public class App {
	public static void main(String[] args) {

		User user = new User();
		user.setId(2);
		user.setName("shivam");
		user.setEmail("s@1234");
		user.setPassword("1234");
		user.setGender("Male");
		user.setCity("goa");

		Configuration cfg = new Configuration();
		cfg.configure("/in/sp/config/hibernate.cfg.xml");

		SessionFactory sessionfactory = cfg.buildSessionFactory();
		// session factory is used to create session.it is a heavy weight object and it
		// is thread safe.we do not create session factory again and again
		Session session = sessionfactory.openSession();
		// session is used to perform crud operations.it is a light weight object and it
		// is not thread safe.we create session again and again
		Transaction transaction = session.beginTransaction();
		// transaction is used to perform commit and rollback operations.it is a light
		// weight object and it is not thread safe.we create transaction again and again

		// ---insert operation---
//    	try {
//			session.save(user);
//			transaction.commit();
//			System.out.println("Data inserted successfully");
//		} catch (Exception e) {
//			transaction.rollback();
//			e.printStackTrace();
//			System.out.println("Data insertion failed");
//		}

		// ---update operation---

//		try {
//			User user2 = session.get(User.class, 2L);
//			user2.setCity("mumbai");
//			session.saveOrUpdate(user2);
//			transaction.commit();
//			System.out.println("Data updated successfully");
//		} catch (Exception e) {
//			transaction.rollback();
//			e.printStackTrace();
//			System.out.println("Data updation failed");
//		}

		// ---delete operation---
//		try {
//			User user2 = session.get(User.class, 2L);
//			session.delete(user2);
//			transaction.commit();
//			System.out.println("Data deleted successfully");
//		} catch (Exception e) {
//			transaction.rollback();
//			e.printStackTrace();
//			System.out.println("Data deletion failed");
//		}

		// ---select operation---
		
		// in select operation we do not need to start transaction because we are not modifying data in database.we are just fetching data from database.so we can directly use session.get() method to fetch data from database.
		try {
			User user2 = session.get(User.class, 1L);
			System.out.println(user2.getId());
			System.out.println(user2.getName());
			System.out.println(user2.getEmail());
			System.out.println(user2.getPassword());
			System.out.println(user2.getGender());
			System.out.println(user2.getCity());

			System.out.println("Data selected successfully");
		} catch (Exception e) {

			e.printStackTrace();
			System.out.println("Data selection failed");
		}
	}

}
