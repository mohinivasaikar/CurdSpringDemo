package in.strikes.curdSpringDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication
public class CurdSpringDemoApplication {

	public static void main(String[] args) {



		SpringApplication.run(CurdSpringDemoApplication.class, args);

		System.out.println("hello");
	}



}
