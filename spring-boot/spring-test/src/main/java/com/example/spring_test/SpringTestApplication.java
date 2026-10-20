package com.example.spring_test;
import com.testImportu.Cizinec;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;


@SpringBootApplication(scanBasePackages = {"com.testImportu", "com.example.spring_test"})
public class SpringTestApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext ctx = SpringApplication.run(SpringTestApplication.class, args);

		Pozdrav pozdrav = ctx.getBean(Pozdrav.class);
		System.out.println(pozdrav.pozdrav());

		UkolService ukoly = ctx.getBean(UkolService.class);
		UkolRepository aa = ukoly.repo;
		System.out.println(aa);
		UkolRepository springovy = ctx.getBean(UkolRepository.class);
		System.out.println(springovy);
		System.out.println(springovy==aa);


		Cizinec ciz = ctx.getBean(Cizinec.class);
		System.out.println(ciz.ahoj());
	}

}
