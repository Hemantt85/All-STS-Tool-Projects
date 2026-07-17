package in.sp.main;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import in.sp.main.dao.UserDao;
import in.sp.main.entity.User;

@SpringBootApplication
public class SpringBootProjectJdbcCrudApplication implements CommandLineRunner 
{
	@Autowired
	private UserDao userDao;
	
	
	public static void main(String[] args) {
		SpringApplication.run(SpringBootProjectJdbcCrudApplication.class, args);
	}
	@Override
	public void run(String... args) throws Exception {
		
		//----------INSERT OPERATION----------------
//		User user1=new User("John Doe", "john@123", "male", "New York");
//		boolean insertStatus=userDao.insertUser(user1);
//		if(insertStatus)
//			{
//				System.out.println("User inserted successfully");
//			}
//		else
//			{
//				System.out.println("User insertion failed");
//			}
//		
//		
		// ---------UPDATE OPERATION 1----------------
//		User user2=new User("John Doe", "john@123", "male","Los Angeles");
//		boolean status=userDao.updateUser(user2);
//		if(status) {
//			System.out.println("User updated successfully");
//		}
//		else
//		{
//			System.out.println("User updation failed");
//		}
		
		// ---------UPDATE OPERATION 2----------------
//		User user=userDao.getUserByEmail("john@123");
//		user.setCity("Chicago");
//		boolean status=userDao.updateUser(user);
//		if(status) {
//			System.out.println("User updated successfully");
//		}
//		else
//		{
//			System.out.println("User updation failed");
//		}
		
		// ---------DELETE OPERATION----------------
//		boolean status=userDao.deleteUserbyEmail("john@123");
//		if(status) {
//			System.out.println("User deleted successfully");
//		}
//		else
//		{
//			System.out.println("User deletion failed");
//		}		
		
		// ---------SELECT OPERATION 1----------------
		//select 1 user
//		User user=userDao.getUserByEmail("john@123");
//		System.out.println("Name:"+user.getName());
//		System.out.println("Email:"+user.getEmail());
//		System.out.println("Gender:"+user.getGender());
//		System.out.println("City:"+user.getCity());
		
		//---------SELECT OPERATION 2----------------
		//select all users
		List<User> users=userDao.getAllUsers();
		for(User user:users) {
			System.out.println("Name:"+user.getName());
			System.out.println("Email:"+user.getEmail());
			System.out.println("Gender:"+user.getGender());
			System.out.println("City:"+user.getCity());
			System.out.println("=====================================");
 }
	}}
