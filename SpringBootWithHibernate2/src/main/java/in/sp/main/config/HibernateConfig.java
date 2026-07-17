package in.sp.main.config;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateConfig {
	public static SessionFactory getSessionFactory() {
		Configuration cfg = new Configuration();
		cfg.configure("/in/sp/main/resources/hibernate.cfg.xml");

//	SessionFactory sessionFactory = cfg.buildSessionFactory();
//	return sessionFactory;

		// OR

		return cfg.buildSessionFactory();
	}
}
