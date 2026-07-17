package in.sp.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import in.sp.main.entities.User;

@SpringBootApplication
public class SpringBootWithHibernate1Application {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootWithHibernate1Application.class, args);
		
		Configuration cfg = new Configuration();
		cfg.configure("/in/sp/main/config/hibernate.cfg.xml");
		
		SessionFactory sessiofactory = cfg.buildSessionFactory();// IT IS A HEAVY OBJECT, IT IS CREATED ONLY ONCE AND USED MULTIPLE TIMES
		Session session = sessiofactory.openSession();
		//Transaction transaction = session.beginTransaction();
		
		try {
			User user = session.get(User.class, 1L);
			if(user != null) {
				System.out.println("User id : "+user.getId());
				System.out.println("User name : "+user.getName());
				System.out.println("User email : "+user.getEmail());
				System.out.println("User password : "+user.getPassword());
				System.out.println("User gender: "+user.getGender());
				System.out.println("User city : "+user.getCity());
	}		else {
				System.out.println("User not found with id : 1");
			}
		} catch (Exception e) {
			e.printStackTrace();
		} 
		
	}

}
