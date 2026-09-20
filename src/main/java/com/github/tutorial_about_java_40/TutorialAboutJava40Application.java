package com.github.tutorial_about_java_40;

import java.util.Arrays;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TutorialAboutJava40Application {

	public static void main(String[] args) {
		SpringApplication.run(TutorialAboutJava40Application.class, args);
	}

	/**
	 * (This runs on startup.)
	 * 
	 * Retrieve (the names of) all the «bean definitions»
	 * that were created by your application
	 * or
	 * that were automatically added by Spring Boot;
	 * 
	 * sort them;
	 * 
	 * and print them.
	 */
	@Bean
	public CommandLineRunner commandLineRunner(ApplicationContext ctx) {

		return args -> {
			System.out.println("Let's inspect all the «bean definitions» (registered in the «Spring IoC container»):");

			String[] beanDefinitionNames = ctx.getBeanDefinitionNames();
			Arrays.sort(beanDefinitionNames);
			for (String beanDefinitionName : beanDefinitionNames) {
				System.out.println(beanDefinitionName);
			}
		};

	}

}
