//pojo class
package com.birlasoft.customerportal.model;

public class ParkingVo {
	
	// data members	
	private String parkingPhoneNumber;
	private String parkingAadharID;
	private String parkingInTime;
	private String parkingOut;
	
	// getter and setters
	public String getParkingPhoneNumber() {
		return parkingPhoneNumber;
	}
	public void setParkingPhoneNumber(String parkingPhoneNumber) {
		this.parkingPhoneNumber = parkingPhoneNumber;
	}
	public String getParkingAadharID() {
		return parkingAadharID;
	}
	public void setParkingAadharID(String parkingAadharID) {
		this.parkingAadharID = parkingAadharID;
	}
	public String getParkingInTime() {
		return parkingInTime;
	}
	public void setParkingInTime(String parkingInTime) {
		this.parkingInTime = parkingInTime;
	}
	public String getParkingOut() {
		return parkingOut;
	}
	public void setParkingOut(String parkingOut) {
		this.parkingOut = parkingOut;
	}
	
	//parameterized constructor
	public ParkingVo(String parkingPhoneNumber, String parkingAadharID, String parkingInTime, String parkingOut) {
		super();
		this.parkingPhoneNumber = parkingPhoneNumber;
		this.parkingAadharID = parkingAadharID;
		this.parkingInTime = parkingInTime;
		this.parkingOut = parkingOut;
	}
	
	//Default constructor
	public ParkingVo() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	// to string() method
	@Override
	public String toString() {
		return "ParkingVo [parkingPhoneNumber=" + parkingPhoneNumber + ", parkingAadharID=" + parkingAadharID
				+ ", parkingInTime=" + parkingInTime + ", parkingOut=" + parkingOut + "]";
	}

	
	
	
}
