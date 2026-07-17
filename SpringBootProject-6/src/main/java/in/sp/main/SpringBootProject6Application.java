package in.sp.main;

import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootProject6Application {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringBootProject6Application.class, args);
		MyClass myclass = context.getBean(MyClass.class);
		myclass.printmessage("Spring Boot");
	}

}
