package com.jwt.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JwtExampleApplication {

	public static void main(String[] args) {
		SpringApplication.run(JwtExampleApplication.class, args);
	}

}
//http://localhost:8082/auth/login post
//http://localhost:8083/home/user get
//eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJhZG1pbiIsImlhdCI6MTc2MDYzNDcxMSwiZXhwIjoxNzYwNjUyNzExfQ.OYdjaGCaQSxfWrRC_7qbg-DhcSon-FmhlGC6rofmPLim9YGDBlRBCx9cNk9au6rZ8buWatMlaiwf9TaDhvOWvQ