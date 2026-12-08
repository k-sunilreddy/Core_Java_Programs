package com.array;

import java.util.Arrays;
import java.util.Scanner;

// SUm of Sub Array
public class SumofSubarray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Main Method Started..!");
		int [] arr= {1,-1,5,3,9};
		System.out.println("elements in an array:"+Arrays.toString(arr));
		
		int maxsum=0;
		int k=sc.nextInt();
		
		for(int i=0;i<arr.length;i++)
		{
			int sum=0;
			int x=i;
			for(int j=1;j<=k;j++)
			{
				sum+=arr[x];
				x++;
				if(x==arr.length)
				{
					x=0;
				}
			}
			if(sum>maxsum)
			{
				maxsum=sum;
				
			}
		}
		System.out.println("Maximum Sub array Sum :"+maxsum);
		System.out.println("----------------------------------");
		sc.close();
	}

}
