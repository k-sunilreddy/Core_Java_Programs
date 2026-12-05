package com.exceptionhandling.uncheckedexception;

import java.util.Scanner;

public class ArithmeticException {

	public static void main(String[] args) {
		System.out.println("Main Method Started..!");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the value of a:");
		int a=sc.nextInt();
		System.out.println("Enter the value of b:");
		int b=sc.nextInt();
		
		System.out.println(a/b); // here we get compile time error (i.e) Arithmetic Exception, when any number is divided by zero.
		// hence the compiler will stop here, not move forward to execute another statements.
	}

}
