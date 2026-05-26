package com.birlasoft.customerportal.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.birlasoft.customerportal.exception.CustomerDatabaseException;
import com.birlasoft.customerportal.model.PaymentVo;
import com.birlasoft.customerportal.util.DBOracleConnection;

public class PaymentDAOImpl implements PaymentDAO {
	
	// loading drivers
				public PaymentDAOImpl()
				{
					try
					{
					DBOracleConnection.loadDriver();
					}
				catch(ClassNotFoundException e)
				{
					System.out.println("driver not found");
				}
				}

	@Override
	public boolean addPaymentDetails(PaymentVo payment) {
		// TODO Auto-generated method stub
		Connection  con=null;
		PreparedStatement  pStat=null; 
		
		boolean result=true;//checkCustId(customer.getCustPhoneNo());
		
		  if(result)
		  {
			  
			  try
			  {
			con= DBOracleConnection.getOracleConnection();
			  }
			  catch(CustomerDatabaseException e)
			  {
				  System.out.println("problem in connection "+e);
			  }
			  
			   try
			   {
			  
			 String Query = "insert into payment values (?,?,?,?)";
			 
			  pStat = con.prepareStatement(Query);
			  
			  pStat.setString(1, payment.getPaymentPhoneNumber());
			  pStat.setString(2, payment. getPaymentMode());
			  pStat.setString(3, payment.getTotalAmount());
			  pStat.setString(4, payment.getPaymentStatus());
			  
			//  pStat.setDate(, x);
			  //  java.sql.Date  java.util.Date
			                
			  int updateResult=    pStat.executeUpdate();
			    if(updateResult>=1)
			    {
			    	result=true;
			    }
			    else
			    {
			    	result=false;
			    }
			  
			   }
			   catch(SQLException e)
			   {
				   System.out.println("problem in inserting payment details"+e);
			   }
			  
		  }
		  else
		  {
			  result=false;
		  }
		  return result;
	}
/*
	private boolean checkCustId(String custPhoneNo) {
		// TODO Auto-generated method stub
		boolean  custPhoneNoResult= true;
		Connection  con=null;
		PreparedStatement  pStat=null; 
		try
		{
		
		  con = DBOracleConnection.getOracleConnection();
		}
		catch(CustomerDatabaseException e)
		{
			System.out.println("Problem in connection :"+e);
		}
		
		String CustPhoneNoQuery= "SELECT PhoneNumber FROM customer";
		try
		{
	    pStat = con.prepareStatement(CustPhoneNoQuery);
	    
	    ResultSet  result= pStat.executeQuery();
	    
	          while(result.next())
	          {
	        	  String custPhoneNumber = result.getString(1);
	        	  if(custPhoneNumber.equals(custPhoneNo))
	        	  {
	        		  custPhoneNoResult=false;
	        		  break;
	        	  }
	        	  
	          }
	    
	    
		}
		catch(SQLException e)
		{
		System.out.println(" problem in select statment of cust id"+e);
		
		}
		return custPhoneNoResult;

	}






	@Override
	public List<CustomerVo> getCustomerByAddress(String Address) {
		// TODO Auto-generated method stub
		Connection  con=null;
		PreparedStatement  pStat=null; 
		List<CustomerVo>  custList=null;
		 
		  try
		  {
		con= DBOracleConnection.getOracleConnection();
		  }
		  catch(CustomerDatabaseException e)
		  {
			  System.out.println("problem in connection "+e);
		  }
		  
		  try
		  {
			String  SearchQuery= "SELECT FirstName , LastName from customer where Address=?";
			  pStat=con.prepareStatement(SearchQuery);
			  pStat.setString(1, Address);
			ResultSet  res=  pStat.executeQuery();
			   custList= new ArrayList<CustomerVo>();
			while(res.next())
			{
				CustomerVo  customer = new CustomerVo();
				String FirstName = res.getString(1);
				//String PhoneNumber = res.getString(2);
				
				customer.setCustFirstName(FirstName);
				//customer.setCustPhoneNo(PhoneNumber);
				
				custList.add(customer);
			}
			  
		  }
		  catch(SQLException e)
		  {
			  System.out.println("problem in serach "+e);
		  }
		
		
		return custList;
	}*/

}