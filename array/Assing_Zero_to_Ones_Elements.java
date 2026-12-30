package com.array;

// Making the zeros to the rows and columns where the element number found 1.

public class Assing_Zero_to_Ones_Elements {

	public static void main(String[] args) {
		
		System.out.println("Main Method Started..!\n");
		
		System.out.println("Original Matrix :");
		int [][] arr= {{1,1,0},{1,1,1},{0,1,1}};
		
		// printing the original matrix
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				System.out.print(arr[i][j] + " ");
				
			}
			System.out.println();
		}
		
		System.out.println("\nResult Matrix :");
		boolean [] rows = new boolean[arr.length];
		boolean [] columns=new boolean[arr.length];
		
		
		// identify the zeros in the matrix
		
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr.length;j++)
			{
				if(arr[i][j]==0)
				{
					rows[i]=true;
					columns[j]=true;
				}
			}
		}
		
		
		// making the zeros for rows and columns
		
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr.length;j++)
			{
				if(rows[i] || columns[j])
				{
					arr[i][j]=0;
				}
			}
		}
		
		
		// print the matrix
		
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr.length;j++)
			{
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
	}

}
