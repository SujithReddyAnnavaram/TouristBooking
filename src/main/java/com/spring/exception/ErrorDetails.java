package com.spring.exception;

public class ErrorDetails {
private String statusCode;
private String message;
public String getStatusCode() {
	return statusCode;
}
public void setStatusCode(String statusCode) {
	this.statusCode = statusCode;
}
public String getMessage() {
	return message;
}
public void setMessage(String message) {
	this.message = message;
}
public ErrorDetails(String statusCode, String message) {
	super();
	this.statusCode = statusCode;
	this.message = message;
}
public ErrorDetails() {
	super();
	
}
@Override
public String toString() {
	return "ErrorDetails [statusCode=" + statusCode + ", message=" + message + "]";
}



}
