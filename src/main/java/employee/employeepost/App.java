package employee.employeepost;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages= {
		"empoyee.employeepost",
		"Controller",
		"model"
})
public class App {
	  public static void main(String[] args) {
		  System.out.println("Spring Application Started....");
	        SpringApplication.run(App.class, args);
	    }
	}