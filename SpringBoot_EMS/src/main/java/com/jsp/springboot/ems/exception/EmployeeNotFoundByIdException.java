package com.jsp.springboot.ems.exception;

public class EmployeeNotFoundByIdException extends RuntimeException{
	private String messgae;

	public EmployeeNotFoundByIdException(String messgae) {
		super();
		this.messgae =messgae;
	}

	public String getMessgae() {
		return messgae;
	}

	public void setMessgae(String messgae) {
		this.messgae = messgae;
	}

}
