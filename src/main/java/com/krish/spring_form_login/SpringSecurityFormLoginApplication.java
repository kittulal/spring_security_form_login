package com.krish.spring_form_login;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

@SpringBootApplication
@EnableWebSecurity
public class SpringSecurityFormLoginApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringSecurityFormLoginApplication.class, args);
	}

}
