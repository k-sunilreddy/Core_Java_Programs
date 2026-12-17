package com.array;

import java.util.Arrays;

public class Sum_Of_Integers_In_ObjectArray {

	public static void main(String[] args) {
		
		Object[] obj= {10,20,new Object[] {10,20,30},new Object[] {50,60}}; //200
		int sum=0;
		for(int i=0;i<obj.length;i++)
		{
			System.out.println(obj[i]); 
			
			if(obj[i] instanceof Object[]) // 10 instanceof 10 --> T
			{
				System.out.println(Arrays.deepToString(obj));// 10,20,
				Object[] s=(Object[]) obj[i];
				for(Object j:s)
				{
					int arr=(int) j;
					sum+=arr;
				}
				
			}
			
			else
			{
				int arr1=(int) obj[i];
				sum+=arr1; //10+20+
			}
		}
		System.out.println("Sum of Integer in Object Array :"+sum);
	}

}
