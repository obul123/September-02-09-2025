package com.projectOne.projectOne.exceptions;

public class ExceptionStucture {
	
	private String message;
	private int severity;
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public int getSeverity() {
		return severity;
	}
	public void setSeverity(int severity) {
		this.severity = severity;
	}
	@Override
	public String toString() {
		return "ExceptionStucture [message=" + message + ", severity=" + severity + "]";
	}
	
	

}
