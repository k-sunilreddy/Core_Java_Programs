package com.array;

import java.util.Arrays;
import java.util.Scanner;

// finding the least element that would be replaced with greatest element.

public class GreatestElementReplacement {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		int arr[]= {2,7,3,1,15,12};
		
		int result[]=new int[arr.length];
		// Output : [7,15,15,15,-1,15]
		
		System.out.println("Original elements in the ARRAY :"+Arrays.toString(arr));
		
		for(int i=0;i<arr.length;i++)
		{
			result[i]=-1;
			
			for(int j=1;j<arr.length;j++)
			{
			
				int index=(i+j)%arr.length;
				
				if(arr[i]<arr[index])
				{
					result[i]=arr[index];
					break;
				}
			}
		}
		
		
		System.out.println("Result Array :"+Arrays.toString(result));
	}

}
