//pojo class

package com.birlasoft.customerportal.model;

public class CustomerVo {
	
// data members	
	private String custFirstName;
	private String custLastName;
	private String custPhoneNo;
	private String custAddress;
	private String custGender;
	
	// getter and setters
	
	public String getCustFirstName() {
		return custFirstName;
	}
	public void setCustFirstName(String custFirstName) {
		this.custFirstName = custFirstName;
	}
	public String getCustLastName() {
		return custLastName;
	}
	public void setCustLastName(String custLastName) {
		this.custLastName = custLastName;
	}

	
	
	public String getCustPhoneNo() {
		return custPhoneNo;
	}
	public void setCustPhoneNo(String custPhoneNo) {
		this.custPhoneNo = custPhoneNo;
	}
	public String getCustAddress() {
		return custAddress;
	}
	public void setCustAddress(String custAddress) {
		this.custAddress = custAddress;
	}
	public String getCustGender() {
		return custGender;
	}
	public void setCustGender(String custGender) {
		this.custGender = custGender;
	}
	
	
	//parameterized constructor
	
	public CustomerVo(String custPhoneNo, String custFirstName, String custLastName,String custAddress,
			String custGender) {
		super();
		this.custPhoneNo = custPhoneNo;
		this.custFirstName = custFirstName;
		this.custLastName = custLastName;
		this.custAddress = custAddress;
		this.custGender = custGender;
	}
	
	
	
	// to string() method
	@Override
	public String toString() {
		return "CustomerVo [custFirstName=" + custFirstName + ", custLastName=" + custLastName + ", custPhoneNo="
				+ custPhoneNo + ", custAddress=" + custAddress + ", custGender=" + custGender + "]";
	}
	
	//Default constructor
	public CustomerVo() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
