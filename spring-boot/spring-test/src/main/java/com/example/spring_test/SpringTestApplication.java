package com.example.spring_test;
import com.testImportu.Cizinec;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.Random;


@SpringBootApplication(scanBasePackages = {"com.testImportu", "com.example.spring_test"})
public class SpringTestApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext ctx = SpringApplication.run(SpringTestApplication.class, args);

		Pozdrav pozdrav = ctx.getBean(Pozdrav.class);
		System.out.println(pozdrav.pozdrav());

		UkolService ukoly = ctx.getBean(UkolService.class);
		UkolRepository ur = ctx.getBean(UkolRepository.class);
		System.out.println(ur.najdiVse());

		NahodaService random = ctx.getBean(NahodaService.class);

		for (int i = 0; i < 20; i++){
			System.out.println(random.vratRandomCislo());
		}
		System.out.println(ctx.getBean(AppProperties.class).uvitani());

	}

}
