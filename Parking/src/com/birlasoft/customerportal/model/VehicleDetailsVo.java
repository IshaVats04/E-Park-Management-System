//pojo class
package com.birlasoft.customerportal.model;

public class VehicleDetailsVo {
	
	//data members
	private String vehicleDetailsAadharId;
	private String vehicleDetailsName;
	private String vehicleNumber;
	private String vehicleParkingSlot;
	
	//getters and setters
	public String getVehicleDetailsAadharId() {
		return vehicleDetailsAadharId;
	}
	public void setVehicleDetailsAadharId(String vehicleDetailsAadharId) {
		this.vehicleDetailsAadharId = vehicleDetailsAadharId;
	}
	public String getVehicleDetailsName() {
		return vehicleDetailsName;
	}
	public void setVehicleDetailsName(String vehicleDetailsName) {
		this.vehicleDetailsName = vehicleDetailsName;
	}
	public String getVehicleNumber() {
		return vehicleNumber;
	}
	public void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}
	public String getVehicleParkingSlot() {
		return vehicleParkingSlot;
	}
	public void setVehicleParkingSlot(String vehicleParkingSlot) {
		this.vehicleParkingSlot = vehicleParkingSlot;
	}
	
	//parameterized constructor
	public VehicleDetailsVo(String vehicleDetailsAadharId, String vehicleDetailsName, String vehicleNumber,
			String vehicleParkingSlot) {
		super();
		this.vehicleDetailsAadharId = vehicleDetailsAadharId;
		this.vehicleDetailsName = vehicleDetailsName;
		this.vehicleNumber = vehicleNumber;
		this.vehicleParkingSlot = vehicleParkingSlot;
	}
	
	//default constructor
	public VehicleDetailsVo() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	// to string() method
	@Override
	public String toString() {
		return "VehicleDetailsVo [vehicleDetailsAadharId=" + vehicleDetailsAadharId + ", vehicleDetailsName="
				+ vehicleDetailsName + ", vehicleNumber=" + vehicleNumber + ", vehicleParkingSlot=" + vehicleParkingSlot
				+ "]";
	}
	
	
	
	

}
