package com.src.mn;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan({"com.src.controller","com.src.dao","com.src.service"})
public class StudentManagementSystemSpringbootwebApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudentManagementSystemSpringbootwebApplication.class, args);
	}

}
