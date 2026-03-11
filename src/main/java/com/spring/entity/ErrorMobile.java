package com.spring.entity;

public class ErrorMobile {

	  private int status;
	  private String error;
      private String details;
      
	public ErrorMobile(int status, String error, String details) {
		super();
		this.status = status;
		this.error = error;
		this.details = details;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
	}
	public String getDetails() {
		return details;
	}
	public void setDetails(String details) {
		this.details = details;
	}

}
