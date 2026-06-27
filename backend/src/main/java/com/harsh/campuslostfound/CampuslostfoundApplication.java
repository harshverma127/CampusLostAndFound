package com.harsh.campuslostfound;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class CampuslostfoundApplication {

	public static void main(String[] args) {
		SpringApplication.run(CampuslostfoundApplication.class, args);
	}

}
