package com.array;

import java.util.Arrays;

// implementing the Matrix from given matrix.

public class MatrixArrayImplementation {

	public static void main(String[] args) {
		
		// Initial declaration of an array
		int [] arr= {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16};
		
		int k=0;
		
		// convert given 1D array into 2D array
		int matrix[][]=new int[4][4];
		
		for(int i=0;i<4;i++)
		{
			for(int j=0;j<4;j++)
			{
				matrix[i][j]=arr[k++];
			}
		}
		
		matrix(matrix);
		
		for(int i=0;i<4;i++)
		{
			if(i%2==0)
			{
				int left = 0;//1
				int right=matrix[i].length-1;//2
				
				while(left <= right) // 0 < 3
				{
					
					int temp=matrix[i][left];
					matrix[i][left]=matrix[i][right];//4
					matrix[i][right]=temp;
					left ++;	
					right -- ;
				}// 4 2 3 1  4 3 2 1
			}
			else
			{
				for(int j=0;i<4;i++)
				{
					if(i==j)
					{
						continue;
					}
					matrix[i][j]=2*matrix[i][j];
				}
			}
		}
			System.out.println(Arrays.deepToString(matrix));
	}

	private static void matrix(int [][]matrix) {
		for(int i=0;i<4;i++)
		{
			for(int j=0;j<4;j++)
			{
				System.out.print(matrix[i][j] + "\t");
			}
			System.out.println();
		}
	}

}
