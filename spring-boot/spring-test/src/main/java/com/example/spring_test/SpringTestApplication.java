package com.example.spring_test;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;


@SpringBootApplication
public class SpringTestApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext ctx = SpringApplication.run(SpringTestApplication.class, args);

		Pozdrav pozdrav = ctx.getBean(Pozdrav.class);
		System.out.println(pozdrav.pozdrav());
	}

}
