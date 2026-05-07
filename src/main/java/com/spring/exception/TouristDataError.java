package com.spring.exception;

public class TouristDataError extends RuntimeException{
	String msg;
public TouristDataError(String message) {
	super(message);
	this.msg=message;
}
}
