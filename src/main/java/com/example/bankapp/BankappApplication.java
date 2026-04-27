package com.example.bankapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication
public class BankappApplication {

	public static void main(String[] args) {


        SpringApplication.run(BankappApplication.class, args);

	}

}
