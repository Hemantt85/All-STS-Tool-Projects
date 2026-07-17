package in.sp.main;

import org.springframework.stereotype.Component;

@Component
public class MyClass 
{
	public void printmessage(String name)
	{
		System.out.println("Hello "+name);
	}
}
