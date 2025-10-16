package com.elearning_backend1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;
@EnableTransactionManagement

@SpringBootApplication
public class ElearningBackend1Application {

	public static void main(String[] args) {
		SpringApplication.run(ElearningBackend1Application.class, args);
	}

}
