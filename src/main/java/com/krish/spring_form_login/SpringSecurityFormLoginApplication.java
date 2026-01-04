package com.krish.spring_form_login;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
@EnableWebSecurity
@ComponentScan(basePackages = "com.krish.spring_form_login")
@EntityScan("com.krish.spring_form_login.entity")
@EnableJpaRepositories("com.krish.spring_form_login.repository")
public class SpringSecurityFormLoginApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringSecurityFormLoginApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {

    }
}
