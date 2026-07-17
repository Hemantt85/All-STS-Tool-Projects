package in.sp.main.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import in.sp.main.entity.User;
import in.sp.main.mapper.UserRowMapper;

@Repository
public class UserDao {
	// we have to autowire simply jdbctemplate only because spring boot will
	// automatically configure the datasource and jdbctemplate bean objectfor us and
	// we can directly use it to perform database operations
	// we only make reference to jdbctemplate and we can use it to perform database
	// operations like insert, update, delete and select
	@Autowired
	private JdbcTemplate jdbcTemplate;

	// insert user into database using jdbctemplate update method

//	public boolean insertUser(User user)
//	{
//	 boolean status=false;
//	 try {
//		 String Insert_sql_query="insert into users(name,email,gender,city) values(?,?,?,?)";
//		 int count=jdbcTemplate.update(Insert_sql_query,user.getName(),user.getEmail(),user.getGender(),user.getCity());
//		 if(count>0)
//		 {
//			 status=true;
//		 }
//		 else
//		 {
//			 status=false;
//		 }
//	 }
//	 catch(Exception e)
//	 {
//		 e.printStackTrace();
//	 }
//	 return status;
//
//}
//	// update user in database using jdbctemplate update method

//	public boolean updateUser(User user) {
//		boolean status = false;
//		try {
//			String update_sql_query = "update users set name=?,gender=?, city=? where email=?";
//			int count = jdbcTemplate.update(update_sql_query, user.getName(), user.getGender(), user.getCity(),
//					user.getEmail());
//			if (count > 0) {
//				status = true;
//			} else {
//				status = false;
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return status;
//	}
	
	// delete user from database using jdbctemplate update method
//	public boolean deleteUserbyEmail(String email) {
//		boolean status = false;
//		try {
//			String delete_sql_query = "delete from users where email=?";
//			int count = jdbcTemplate.update(delete_sql_query, email);
//			if (count > 0) {
//				status = true;
//			} else {
//				status = false;
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return status;
//	}
	
	//select only 1 user from database using jdbctemplate queryForObject method
		public User getUserByEmail(String email) {
			String select_sql_query = "select * from users where email=?";
			return jdbcTemplate.queryForObject(select_sql_query, new UserRowMapper(), email);
			}
		
		//ye class hum alg alg package me bna di hai mapper package me and uska reference hum yaha bna rhe hai jdbctemplate query method me
		//or agar bha n bna rhe hote to hum is class ko yaha bhi bna sakte the as inner class ke roop me but humne alg package me bna di hai to ki code clean rhe aur reusability bhi ho
//		public static class UserRowMapper implements RowMapper<User>
//		{
//			@Override
//			public User mapRow(ResultSet rs, int rowNum) throws SQLException {
//				User user=new User();  //***
//				user.setName(rs.getString("name"));
//				user.setEmail(rs.getString("email"));
//				user.setGender(rs.getString("gender"));
//				user.setCity(rs.getString("city"));
//				return user;
//	}
//}
		//select all users from database using jdbctemplate query method
		public List<User> getAllUsers() {
			String select_sql_query = "select * from users";
			return jdbcTemplate.query(select_sql_query, new UserRowMapper());
			}
		}