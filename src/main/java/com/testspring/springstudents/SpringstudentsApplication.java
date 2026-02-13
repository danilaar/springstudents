package com.testspring.springstudents;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringstudentsApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringstudentsApplication.class, args);
	}

}

// в зависимости от конфига выбирать использовать базу или inmemory
