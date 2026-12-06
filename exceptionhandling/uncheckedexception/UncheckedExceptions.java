package com.exceptionhandling.uncheckedexception;

import java.util.Scanner;

// Unchecked Exceptions --> Arithmetic Exception , ArrayIndexOutOfBoundException, NullPointerException, NumberFormatException, StringIndexOutOfBoundException.

public class UncheckedExceptions{

	public static void main(String[] args){
		System.out.println("Main method Started..!");
		System.out.println("------- Demostrating the Unchecked Exceptions-------\n");
		
		// Arithmetic Exception
		Scanner sc=new Scanner(System.in);
		try
		{
			System.out.println("Enter the value of A:");
			int a=sc.nextInt();
			System.out.println("Enter the value of B:");
			int b=sc.nextInt();
			int result=a/b;
			System.out.println("Result :"+result);
		}
		catch(ArithmeticException a)
		{
			System.out.println("\nArithmetic Exception Occurred");
			System.out.println("Exception Message :"+a.getMessage());
			System.out.println("---------------------------------------------------------");
		}
		
		//ArrayIndexOutOfBoundException
		try
		{
			int []array= {1,2,3,4,5};
			System.out.println("\nElements in an array");
			for(int i=0;i<array.length;i++)
			{
				System.out.println(array[i] + " ");
			}
			System.out.println("Index of 5 value at Array :"+array[5]);
		}
		catch(ArrayIndexOutOfBoundsException ar)
		{
			System.out.println("\nArrayIndexOutBoundOfException Occured");
			System.out.println("Exception Message :"+ar.getMessage());
			System.out.println("---------------------------------------------------------");

		}
		
		// NullPointer Exception
		try
		{
			String str=null;
			System.out.println("\nString Length :");
			int length=str.length();
		}
		catch(NullPointerException np)
		{
			System.out.println("\nNullPointerException Occurred");
			System.out.println("Exception Message :"+np.getMessage());
			System.out.println("---------------------------------------------------------");

		}
		
		// Number Format Exception
		try
		{
			String str1="123ABC";
			System.out.println("Data in the description :"+str1);
			int num=Integer.parseInt(str1);
		}
		catch(NumberFormatException nf)
		{
			System.out.println("\nNumberFormatException Occurred");
			System.out.println("Exception Message is :"+nf.getMessage());
			System.out.println("---------------------------------------------------------");

		}
		
		// StringIndexOutOfBoundException
		
		try
		{
			String message="Java";
			System.out.println("\nCharacters in message :"+message);
			System.out.println("Character Index of 10 in message is :"+message.charAt(10));
		}
		catch(StringIndexOutOfBoundsException s)
		{
			System.out.println("\nStringIndexOutOfBoundException Occurred");
			System.out.println("Exception Message :"+s.getMessage());
			System.out.println("---------------------------------------------------------");

		}
		System.out.println("Main Method Ended..!");
		sc.close();
	}

}
