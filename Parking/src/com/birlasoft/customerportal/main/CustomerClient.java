package com.birlasoft.customerportal.main;

//import java.util.List;
import java.util.Scanner;

import com.birlasoft.customerportal.dao.CustomerDAO;
import com.birlasoft.customerportal.dao.CustomerDAOImpl;
import com.birlasoft.customerportal.dao.ParkingDAO;
import com.birlasoft.customerportal.dao.ParkingDAOImpl;
import com.birlasoft.customerportal.dao.PaymentDAO;
import com.birlasoft.customerportal.dao.PaymentDAOImpl;
import com.birlasoft.customerportal.dao.VehicleDetailsDAO;
import com.birlasoft.customerportal.dao.VehicleDetailsDAOImpl;
import com.birlasoft.customerportal.dao.VehiclesDAO;
import com.birlasoft.customerportal.dao.VehiclesDAOImpl;
import com.birlasoft.customerportal.model.CustomerVo;
import com.birlasoft.customerportal.model.ParkingVo;
import com.birlasoft.customerportal.model.PaymentVo;
import com.birlasoft.customerportal.model.VehicleDetailsVo;
import com.birlasoft.customerportal.model.VehiclesVo;
import com.birlasoft.customerportal.service.CustomerService;
import com.birlasoft.customerportal.service.CustomerServiceImpl;
import com.birlasoft.customerportal.service.VehiclesService;
import com.birlasoft.customerportal.service.VehiclesServiceImpl;



public class CustomerClient {
	
	public static void main(String[] args) {
		
		Scanner  sc = new Scanner(System.in);
		
		CustomerService custService = new CustomerServiceImpl();
		CustomerDAO   custDAO = new CustomerDAOImpl();
		VehiclesService vehiclesService=new VehiclesServiceImpl();
		VehiclesDAO   vehiclesDAO=new VehiclesDAOImpl();
		VehicleDetailsDAO vehicleDetailsDAO=new VehicleDetailsDAOImpl();
		ParkingDAO parkingDAO=new ParkingDAOImpl();
		PaymentDAO paymentDAO=new PaymentDAOImpl();
		
		System.out.println("Customer Application");
		
		System.out.println("Application  Services");
		
		while(true)
		{
			
			System.out.println("Press 1 to Add new Customer");
			System.out.println("Press 2 to Add new vehicles");
			System.out.println("Press 3 to Add Vehicle Details");
			System.out.println("Press 4 to Add Parking Details");
			System.out.println("Press 5 to Add Payment Details");
			
			int userInput = Integer.parseInt(sc.nextLine());
			
			switch(userInput)
			{
			
			case 1:
			{
				System.out.println("Enter customer information:");

				System.out.println("Enter customer Phone number:");
				String PhoneNumber = sc.nextLine();
				
				System.out.println("Enter customer first name:");
				String FirstName = sc.nextLine();
				
				System.out.println("Enter customer last name:");
				String LastName = sc.nextLine();
				
				System.out.println("Enter customer Address:");
				String Address = sc.nextLine();
				
				System.out.println("Enter customer Gender:");
				String Gender= sc.nextLine();
				
				
			CustomerVo  customer = new CustomerVo(PhoneNumber, FirstName, LastName,
					Address,Gender);
			
			boolean result=true;
			
		     if(result)
		     {
		   result=custService.validateCustomerMobileNo(customer);
		 
		    if(result)
		    {
		    	//  validation success
		    	System.out.println("Cusotmer data is validated");
		    	
		   result=	custDAO.addCustomer(customer);
		    	
		   if(result)
		   {
			   System.out.println("Customer added success");
		   }
		   else
		   {
			   System.out.println("problem in inserting customer");
		   }
		    	
		    	
		    	
		    }
		    else
		    {
		    	System.out.println("problem with customer mobile no");
		    }
		
		     }
		     else
		     {
		     System.out.println("problem in customer id ");   	 
		      }
			/*boolean result=true;
			  if(result)
			    {
			
			    	
			    	System.out.println("Cusotmer data is entered");
			    	
			   result=	custDAO.addCustomer(customer);
			    }*/
			 
			break;
			}
			
			case 2:
			{
				System.out.println("Enter vehicle information:");

				System.out.println("Enter customer UniqueId:");
				String AadharId = sc.nextLine();
				
				System.out.println("Enter number of vehicles:");
				String NumberOfVehicles = sc.nextLine();
				
				System.out.println("Enter customer phone number:");
				String PhoneNumber = sc.nextLine();
				
				
			VehiclesVo  vehicles = new VehiclesVo(AadharId, NumberOfVehicles, PhoneNumber);
			boolean result=true;
			
		     if(result)
		     {
		   result=vehiclesService.validateCustId(vehicles);
		 
		    if(result)
		    {
		    	//  validation success
		    	System.out.println("aadhar id is validated");
		    	
		    	result=	vehiclesDAO.addVehicles(vehicles);
		    	
		   if(result)
		   {
			   System.out.println("Vehicles data entered success");
		   }
		   else
		   {
			   System.out.println("problem in inserting ");
		   }
		    	
		    	
		    	
		    }
		    else
		    {
		    	System.out.println("problem with customer aadhar ID");
		    }
		
		     }
		     else
		     {
		     System.out.println("problem in vehicle details ");   	 
		      }
			/*boolean result=true;
			  if(result)
			    {
			    	
			    	System.out.println("Vehicles data is entered");
			    	
			   result=	vehiclesDAO.addVehicles(vehicles);
			    }
			  */
			break;
			}
			
			case 3:
			{
				System.out.println("Enter vehicle details:");

				System.out.println("Enter customer AadharId:");
				String vehicleDetailsAadharId = sc.nextLine();
				
				System.out.println("Enter name of vehicles:");
				String  vehicleDetailsName = sc.nextLine();
				
				System.out.println("Enter vehicle number:");
				String vehicleNumber = sc.nextLine();
				
				System.out.println("Enter vehicle parking slot:");
				String vehicleParkingSlot = sc.nextLine();
				
			VehicleDetailsVo  vehicleDetails = new VehicleDetailsVo(vehicleDetailsAadharId, vehicleDetailsName, vehicleNumber,vehicleParkingSlot);
			boolean result=true;
			  if(result)
			    {
			    
			    	System.out.println("Vehicles details is entered");
			    	
			   result=	vehicleDetailsDAO.addVehicleDetails(vehicleDetails);
			    }
			  
			break;
			}
			
			case 4:
			{
				System.out.println("Enter parking details:");

				System.out.println("Enter customer phone number:");
				String parkingPhoneNumber = sc.nextLine();
				
				System.out.println("Enter customer aadhar id:");
				String  parkingAadharId = sc.nextLine();
				
				System.out.println("Enter parking in time:");
				String parkingInTime = sc.nextLine();
				
				System.out.println("Enter parking out time:");
				String ParkingOutTime = sc.nextLine();
				
			ParkingVo  parking = new ParkingVo(parkingPhoneNumber,parkingAadharId, parkingInTime,ParkingOutTime);
			boolean result=true;
			  if(result)
			    {
			    	
			    	System.out.println("Parking details is entered");
			    	
			   result=	parkingDAO.addParkingDetails(parking);
			    }
			  
			break;
			}
			case 5:
			{
				System.out.println("Enter payment details:");

				System.out.println("Enter customer phone number:");
				String paymentPhoneNumber = sc.nextLine();
				
				System.out.println("Enter customer payment mode:");
				String  paymentMode = sc.nextLine();
				
				System.out.println("Enter parking Total amount:");
				String totalAmount = sc.nextLine();
				
				System.out.println("Enter parking Payment Status:");
				String paymentStatus = sc.nextLine();
				
			PaymentVo  payment = new PaymentVo(paymentPhoneNumber,paymentMode, totalAmount ,paymentStatus);
			boolean result=true;
			  if(result)
			    {
			    	
			    	System.out.println("Payment details is entered");
			    	
			   result=	paymentDAO.addPaymentDetails(payment);
			    }
			  
			break;
			}
			
			}// end of switch
		}
		
		
	}}	 
		
		
		
		
		
		
		
		
	
