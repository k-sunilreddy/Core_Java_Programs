package com.array.fundamentals;

import java.util.Scanner;

// Implementing the Addition Matrix is an operation that adds two or more matrices of same dimensions of their 
// corresponding sides and producing the new matrix of same size.


public class AdditionMatrix_Implementation {

	public static void main(String[] args) {
		
	Scanner sc=new Scanner(System.in);
	
	System.out.println("=========== Addition Matrix Implementation ===========");
	
	System.out.println("Enter the row size :");
	int rowsize=sc.nextInt();

	System.out.println("Enter the Column size :");
	int columnsize=sc.nextInt();
	
	int arr1 [][]=new int[rowsize][columnsize];
	
	System.out.println("Enter the Elements in Matrix 1 :");
	
	for(int i=0;i<rowsize;i++)
	{
		for(int j=0;j<columnsize;j++)
		{
			arr1[i][j]=sc.nextInt();
		}
	}
	
	
	// printing the matrix 1
	
	System.out.println("\nElements in Matrix 1");
	for(int i=0;i<rowsize;i++)
	{
		for(int j=0;j<columnsize;j++)
		{
			
			System.out.print(arr1[i][j] + " ");
		}
		System.out.println();
	}
	
	System.out.println("\nMatrix 2 Implementation ");
	
	System.out.println("\nEnter the Elements in Matrix 2 :");
	
	int arr2 [][]=new int[rowsize][columnsize];
	
	for(int i=0;i<rowsize;i++)
	{
		for(int j=0;j<columnsize;j++)
		{
			arr2[i][j]=sc.nextInt();
		}
	}
	
	// printing the matrix 2
	
	System.out.println("\nElements in Matrix 2");
	for(int i=0;i<rowsize;i++)
	{
		for(int j=0;j<columnsize;j++)
		{
			
			System.out.print(arr2[i][j] + " " );
		}
		System.out.println();
	}
	
	// Adding the two matrices with their corresponding rows and columns
	
	int [][] sum = new int[rowsize][columnsize];
	
	for(int i=0;i<rowsize;i++)
	{
		for(int j=0;j<columnsize;j++)
		{
			sum[i][j]=arr1[i][j]+arr2[i][j];
		}
	}
	
	// Printing the sum of matrix
	
	System.out.println("\nAddition of two Matrices :");
	
	for(int i=0;i<rowsize;i++)
	{
		for(int j=0;j<columnsize;j++)
		{
			System.out.print(sum[i][j] + " ");
		}
		System.out.println();
	}
	sc.close();
	}

}
