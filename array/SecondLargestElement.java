package com.array;

// Find the second largest element in array without sorting.
import java.util.Arrays;

public class SecondLargestElement {

	public static void main(String[] args) {
		int [] arr= {12, 3, 5, 4, 18, 23, 20, 21, 22};
		
		System.out.println("Elements of the in the current array :"+Arrays.toString(arr));
		
		int firstlargest=0;
		int secondlargest=0;
		
		for(int i=0; i<arr.length;i++)
		{
			if(arr[i]>arr[firstlargest])
			{
				secondlargest=firstlargest;
				firstlargest=i;
				
			}
			else if (arr[i] > arr[secondlargest] && arr[i]!=arr[firstlargest])
			{
				secondlargest=i;
				
			}
		}
		System.out.println("Second Largest Element in array :"+arr[secondlargest]);

	}

}
