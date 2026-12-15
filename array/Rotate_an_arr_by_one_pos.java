package com.array;

import java.util.Arrays;

// Rotate an array by one position
public class Rotate_an_arr_by_one_pos {
	
	static void rotate_arr_clock_wise(int arr[])
	{
		if(arr.length == 0)
		{
			return ;
		}
		int n=arr.length;
		
		int temp=arr[n-1];
		for(int i=n-1;i>0;i--)
		{
			arr[i]=arr[i-1];
		}
		arr[0]=temp;
	}
	public static void main(String[] args) {
		int [] arr = {1,2,3,4,5};
		
		System.out.println("Elements in an array :"+Arrays.toString(arr));
		
		rotate_arr_clock_wise(arr);
		System.out.println("Rotated an array by one position :"+Arrays.toString(arr));
		
	}

}
