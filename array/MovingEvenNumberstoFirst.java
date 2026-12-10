package com.array;

import java.util.Arrays;

// moving even numbers to beginning of an array.
public class MovingEvenNumberstoFirst {

	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5,6};
		
		System.out.println("Elements in an Original array :"+Arrays.toString(arr));
		
		int result[]=new int[arr.length];
		
		int index=0;
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]%2==0)
			{
				result[index]=arr[i];
				index++;
			}
		}
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]%2!=0)
			{
				result[index]=arr[i];
				index++;
			}
		}
		System.out.println(Arrays.toString(result));

	}

}
