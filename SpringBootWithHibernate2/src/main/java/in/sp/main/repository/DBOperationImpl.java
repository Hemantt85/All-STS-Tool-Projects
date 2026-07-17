package in.sp.main.repository;

import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import in.sp.main.config.HibernateConfig;
import in.sp.main.entities.User;

@Repository
public class DBOperationImpl implements DBOperations
{

	@Override
	public User getUserDEtails(Long id) {
		User user = null;
		try(Session session = HibernateConfig.getSessionFactory().openSession();
				)
		{
			 user = session.get(User.class, 1L);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
			return user;
		
		}
	}
	