package com.birlasoft.customerportal.service;

import com.birlasoft.customerportal.model.CustomerVo;

public class CustomerServiceImpl implements CustomerService {

	
	
	@Override
	public boolean validateCustomerMobileNo(CustomerVo customer) {
		boolean result=false;
		String  mobile = customer.getCustPhoneNo();
		
		
		   if(mobile !=null && mobile.length()==10)
		   {
			   result=true;
		   }
	
	return result;
	}

}
