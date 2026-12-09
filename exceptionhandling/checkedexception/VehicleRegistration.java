package com.exceptionhandling.checkedexception;

import java.util.Scanner;

// custom exceptions

class InvalidLicenseNumberException extends Exception
{
	public InvalidLicenseNumberException(String message)
	{
		super(message);
	}
}
class InvalidAgeforRegistrationException extends Exception
{
	public InvalidAgeforRegistrationException(String message)
	{
		super(message);
	}
}

class DrivingTestNotQualifiedException extends Exception
{
	public DrivingTestNotQualifiedException(String message)
	{
		super(message);
	}
}

class InsufficientAmountException extends Exception
{
	public InsufficientAmountException(String message)
	{
		super(message);
	}
}

public class VehicleRegistration {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		try
		{
			// Age specification
			System.out.println("Enter the Customer Age :");
			String age=sc.nextLine();
			
			if(age.trim().isEmpty())
			{
				throw new InvalidAgeforRegistrationException("Age is Missing");
			}
			
			int customerage=Integer.parseInt(age);
			if(customerage < 18)
			{
				throw new InvalidAgeforRegistrationException("Age must be greater than 18");
			}
			
			// License Number specification
			
			System.out.println("Enter the License Number :");
			String licensenumber=sc.nextLine();
			
			if(licensenumber.trim().isEmpty())
			{
				throw new InvalidLicenseNumberException("License Number is Missing");
			}
			
			if(licensenumber.length() < 8)
			{
				throw new InvalidLicenseNumberException("License Number must be 8 Characters");
			}
			
			// Driving Test Qualified Specification
			
			System.out.println("Are you qualified Driving Test?(Yes/No)");
			String testQualified=sc.nextLine();
			
			if(testQualified.trim().isEmpty())
			{
				throw new DrivingTestNotQualifiedException("Driving Test Qualification is missing");
			}
			
			if(!testQualified.equalsIgnoreCase("Yes") && !testQualified.equalsIgnoreCase("No"))
			{
				throw new IllegalArgumentException("Please enter your qualification in yes or no");
			}
			
			if(testQualified.equalsIgnoreCase("no"))
			{
				throw new DrivingTestNotQualifiedException("Driving Test is not qualified");
			}
			
			// Insufficient Amount For Registration
			
			System.out.println("Enter the Registration Amount :");
			String resamount = sc.nextLine();
			
			if(resamount.trim().isEmpty())
			{
				throw new InsufficientAmountException("Registration Amount is missing");
			}
			
			double amount=Double.parseDouble(resamount);
			
			if (amount < 1500)
			{
				throw new InsufficientAmountException("Minimum Registration Amount is Rs.1500 ");
			}
			
			
			// If all conditions satisfied
			System.out.println("Registration successful");
		}
		
		catch(InvalidAgeforRegistrationException e)
		{
			System.out.println("Error :"+e.getMessage());
		}
		catch(InvalidLicenseNumberException e)
		{
			System.out.println("Error :"+e.getMessage());
		}
		catch(InsufficientAmountException e)
		{
			System.out.println("Error :"+e.getMessage());
		}
		
		catch(DrivingTestNotQualifiedException e)
		{
			System.out.println("Error :"+e.getMessage());
		}
		
		sc.close();
	}

}
