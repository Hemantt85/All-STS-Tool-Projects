package in.sp.main.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.main.beans.Student;

@Configuration
public class AppConfig {
	@Bean
	public CommandLineRunner cmdLineRunner() {
		return new CommandLineRunner() {

			@Override
			public void run(String... args) throws Exception {
				
				student1().display();
				System.out.println("====================================");
				student2().display();
			}
		};
	}

	@Bean
	public Student student1() {
		return new Student("Ravi", 101, 85.5f);
	}

	@Bean
	public Student student2() {
		return new Student("Raju", 102, 75.5f);
	}
}
