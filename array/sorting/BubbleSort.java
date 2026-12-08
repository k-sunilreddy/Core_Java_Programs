package com.array.sorting;

import java.util.Arrays;

// program to solve the unsorted array using bubble sort algorithm. 

public class BubbleSort {

	public static void main(String[] args) {
		int arr[]= {1,3,4,2,6,7,8};
		int temp=0;
		System.out.println("Before sorting :"+Arrays.toString(arr));
		for(int i=0;i<arr.length;i++)
		{
			boolean status=false;
			for(int j=0;j<arr.length;j++)
			{
				if(arr[i]<arr[j])
				{
					temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		System.out.println("After sorting the array :"+Arrays.toString(arr));
	}

}
