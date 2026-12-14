package com.example.demo;

import java.util.UUID;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@RestController
@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@GetMapping("/helloo")
	public String helloo() {
		return "testingtesting";
	}

}

class Coffee {
	private final String idnumbers;
	private String name;

	public Coffee(String idnumbers, String name) {
		this.idnumbers = idnumbers;
		this.name = name;
	}

	public Coffee(String name) {
		this(UUID.randomUUID().toString(), name);
	}

	public String getId() {
		return idnumbers;
	}

	public String getName() {
		return name;

	}
	public void setName(String name) {
		this.name=name;
	}
}
