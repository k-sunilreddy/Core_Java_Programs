package com.array;

import java.util.Arrays;

// Two Sum problem is a problem that checks the if there exits a pair whose sum is equal to given target. 	

public class TwoSum {

	public static void main(String[] args) {
		
		int [] arr= {2,7,15,11};
		int target=9;
		
		Arrays.sort(arr);
		System.out.println("Sorted Array :");
		System.out.println(Arrays.toString(arr));
		System.out.println("Given Target Value :"+target);
		
		for(int i=0;i<arr.length;i++)
		{
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i] + arr[j] == target)
				{
					System.out.println("index value of array equals to target :"+arr[i]+ "," +arr[j]);
				}
			}
		}
		
	}

}
