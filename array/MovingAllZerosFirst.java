package com.array;

import java.util.Arrays;

// Moving all zeros to beginning of an array without using ArrayList.
public class MovingAllZerosFirst {

	public static void main(String[] args) {
		int arr[]= {1,0,2,4,0,0,5,1};
		System.out.println("Elements in an Original Array :"+Arrays.toString(arr));
		
		int [] result=new int[arr.length];
		
		int index=0;
	
		// moving all zeros elements to the first of an array.
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==0)
			{
				result[index]=arr[i];
				index++;
			}
		}
		// moving all non-zero elements to the last of an array.
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]!=0)
			{
				result[index]=arr[i];
				index++;
			}
		}
		System.out.println("Moved elements to beginning of an array :"+Arrays.toString(result));

	}

}
