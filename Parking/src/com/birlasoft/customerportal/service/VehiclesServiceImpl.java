package com.birlasoft.customerportal.service;

import com.birlasoft.customerportal.model.VehiclesVo;

public class VehiclesServiceImpl implements VehiclesService {

	@Override
	public boolean validateCustId(VehiclesVo vehicles) {
		// TODO Auto-generated method stub
		boolean result=false;
		String  mobile = vehicles.getVehiclesAadharId();
		
		
		   if(mobile !=null && mobile.length()==12)
		   {
			   result=true;
		   }
	
	return result;
	}

	

}
