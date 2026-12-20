package com.payment.payment.processing.system;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class PaymentProcessingSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(PaymentProcessingSystemApplication.class, args);
	}

}
