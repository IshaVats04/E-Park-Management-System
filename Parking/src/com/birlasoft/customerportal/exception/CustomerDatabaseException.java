package com.birlasoft.customerportal.exception;

//public class CustomerDatabaseException {

//}
public class CustomerDatabaseException  extends Exception{
	
	
	public CustomerDatabaseException()
	{
		super();
		
	}
	

	public CustomerDatabaseException(String msg)
	{
		super(msg);
	}
	

	public CustomerDatabaseException(Throwable e)
	{
		super(e);
	}
	

}
