//pojo class
package com.birlasoft.customerportal.model;

public class PaymentVo {

	// data members
	private String paymentPhoneNumber;
	private String paymentMode;
	private String totalAmount;
	private String paymentStatus;
	
	//getters and setters
	public String getPaymentPhoneNumber() {
		return paymentPhoneNumber;
	}
	public void setPaymentPhoneNumber(String paymentPhoneNumber) {
		this.paymentPhoneNumber = paymentPhoneNumber;
	}
	public String getPaymentMode() {
		return paymentMode;
	}
	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}
	public String getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(String totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getPaymentStatus() {
		return paymentStatus;
	}
	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}
	
	//parameterized constructor
	public PaymentVo(String paymentPhoneNumber, String paymentMode, String totalAmount, String paymentStatus) {
		super();
		this.paymentPhoneNumber = paymentPhoneNumber;
		this.paymentMode = paymentMode;
		this.totalAmount = totalAmount;
		this.paymentStatus = paymentStatus;
	}
	
	//default constructor
	public PaymentVo() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	// to string() method
	@Override
	public String toString() {
		return "PaymentVo [paymentPhoneNumber=" + paymentPhoneNumber + ", paymentMode=" + paymentMode + ", totalAmount="
				+ totalAmount + ", paymentStatus=" + paymentStatus + "]";
	}
	
	
	

}
