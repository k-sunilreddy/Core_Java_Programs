package com.array.fundamentals;

import java.util.Arrays;

// checking the given array is sorted in ascending order or not ?

public class CheckArrayIsSorted {

	public static void main(String[] args) {
		
		int [] arr= {1,5,7,2,10,3,9,4,8,6};
		
		boolean status=true;
		
		System.out.println("Elements is origianal array"+Arrays.toString(arr));
		
		for(int i=0;i<arr.length-1;i++)
		{
			if(arr[i]>arr[i+1])
			{
				status=false;
			}
		}
		if(status)
		{
			System.out.println("Given array is in sorted order");
		}
		else
		{
			System.out.println("Given array is not in sorted order");
		}
		
	}

}
