package com.array;

import java.util.Arrays;

// find the pair of numbers from an array that sum equals to given target sum.
// target sum = 70
// array = [3,8,12,17,24,30,39,46,52,60]

public class CheckTargetSum {

	public static void main(String[] args) {
		int arr[]= {3,8,12,17,24,30,39,46,52,60};
		
		System.out.println("Elements in an original array :"+Arrays.toString(arr));
		int targetsum=70;
		int l=0,r=arr.length-1;
		
		while(l < r)// 0 < 9=True,1 < 9=T,2<9 =T,2<8=T,3<8=T,4<8=T,4<7=T,5<6=T,6<6=F.
		{
			int sum =arr[l]+arr[r]; // 3+60=63,8+60=68,12+60=72,12+52=64,17+52=69,24+52=76,24+46=70,30+39=69
			if(sum == targetsum)
			{
				System.out.println("Pair of numbers :"+arr[l] + " " + arr[r]);//24 46
				System.out.println("Index Position of pairs of numbers :"+l +" "+r);
				l++; // 5
				r--; // 6
				
			}
			else if(sum < targetsum )
			{
				l++;//0,1,2,3,4,6
			}
			else
			{
				r--;//9,8,7
			}
		}
		
		
	}

}