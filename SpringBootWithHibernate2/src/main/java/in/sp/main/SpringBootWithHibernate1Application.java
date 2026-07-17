package in.sp.main;

import org.hibernate.Session;
import org.springframework.context.ApplicationContext;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import in.sp.main.entities.User;
import in.sp.main.repository.DBOperations;

@SpringBootApplication
public class SpringBootWithHibernate1Application {

	public static void main(String[] args) {
		ApplicationContext context =SpringApplication.run(SpringBootWithHibernate1Application.class, args);
		DBOperations dbOperations = context.getBean(DBOperations.class);
		User user = dbOperations.getUserDEtails(1L);
		
		if(user!=null)
		{
			System.out.println(user.getName());
			System.out.println(user.getEmail());
		}
		else
		{
			System.out.println("User Not Found");
		}
		
		 
		
	}

}
