package in.sp.main;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import in.sp.main.beans.Student;

@SpringBootApplication
public class SpringBootProject4Application implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootProject4Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Student s1 = getStudent1();
		s1.display();
		System.out.println("********************");
		Student s2 = getStudent2();
		s2.display();
		//Or
//		getStudent1().display();
//		System.out.println("********************");
//		getStudent2().display();
//		
	}
	@Bean
	public Student getStudent1()
	{
		return new Student("Rohit",101,85.5f);
	}
	@Bean
	public Student getStudent2()
	{
		return new Student("Suresh",102,90.5f);
	}

}
