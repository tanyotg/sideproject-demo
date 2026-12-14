package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.MessageResponse;

@RestController
public class HelloController {

	@GetMapping("/hello")
	public String hello() {
		return "Hello Spring Boot";
	}
	@GetMapping("/api/messageUUID")
	public MessageResponse messageUUID() {
		return new MessageResponse("Success");
	}
	@GetMapping("/api/message")
	public MessageResponse message() {
		return new MessageResponse("Success","200");
	}
	@GetMapping("/api/product")
	public MessageResponse[] product(){
		MessageResponse p1 = new MessageResponse("chair",800,"furniture");
		MessageResponse p2 = new MessageResponse("wooden sword",300,"toys");
		MessageResponse p3 = new MessageResponse("steak",1800,"food");
		//return new MessageResponse[] {p1,p2,p3};
		MessageResponse[] arr = new MessageResponse[] {p1,p2,p3};
		return arr;
	}
}
