//pojo class
package com.birlasoft.customerportal.model;

public class VehiclesVo {

	//data members
	private String vehiclesAadharId;
	private String no_Of_Vehicles;
	private String custPhoneNo;
	
	//parameterized constructor
	public VehiclesVo(String vehiclesAadharId, String no_Of_Vehicles, String custPhoneNo) {
		super();
		this.vehiclesAadharId = vehiclesAadharId;
		this.no_Of_Vehicles = no_Of_Vehicles;
		this.custPhoneNo = custPhoneNo;
	}

	//default constructor
	public VehiclesVo() {
		super();
		// TODO Auto-generated constructor stub
	}

	//getter and setter
	public String getVehiclesAadharId() {
		return vehiclesAadharId;
	}

	public void setVehiclesAadharId(String vehiclesAadharId) {
		this.vehiclesAadharId = vehiclesAadharId;
	}

	public String getNo_Of_Vehicles() {
		return no_Of_Vehicles;
	}

	public void setNo_Of_Vehicles(String no_Of_Vehicles) {
		this.no_Of_Vehicles = no_Of_Vehicles;
	}

	public String getCustPhoneNo() {
		return custPhoneNo;
	}

	public void setCustPhoneNo(String custPhoneNo) {
		this.custPhoneNo = custPhoneNo;
	}

	// to string() method
	@Override
	public String toString() {
		return "VehiclesVo [vehiclesAadharId=" + vehiclesAadharId + ", no_Of_Vehicles=" + no_Of_Vehicles
				+ ", custPhoneNo=" + custPhoneNo + "]";
	}
	
	
	
	
}
