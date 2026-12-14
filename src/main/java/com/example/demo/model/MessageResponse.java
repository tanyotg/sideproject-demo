package com.example.demo.model;

import java.util.UUID;

public class MessageResponse {
	private String message;
	private String code;
	
	private String pname;
	private int pnum;
	private String pclass;
	
	public MessageResponse(String message,String code) {
		this.message=message;
		this.code=code;
	}
	public MessageResponse(String message) {
		this(message,UUID.randomUUID().toString() );
	}
	public MessageResponse(String pname,int pnum,String pclass) {
		this.pname=pname;
		this.pnum=pnum;
		this.pclass=pclass;
	}
	public String getMessage() {
		return this.message;
	}
	public String getCode() {
		return this.code;
	}
	public String getPname() {
		return this.pname;
	}
	public String getPclass() {
		return this.pclass;
	}
	public int getPnum() {
		return this.pnum;
	}
}
