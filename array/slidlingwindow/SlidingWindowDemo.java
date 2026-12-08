package com.array.slidlingwindow;

/*The sliding window algorithm is an optimization technique used to turn nested loops into a single loop,
when working with contiguous sequences like arrays or strings.*/ 
/*It reduces time complexity from \(O(N^2)\) to \(O(N)\) by maintaining a dynamic or fixed "window" of elements 
and sliding it across the data.*/
 
import java.util.Scanner;

public class SlidingWindowDemo {

	public static void main(String[] args) {
		System.out.println("Main Method Started..!");
		
		Scanner sc=new Scanner(System.in);
		int users[]= {10,20,30,40,50,60,70};
		
		System.out.println("Enter the size of an array :");
		
		int size=sc.nextInt();
		
		int windowsum=0;
		
		for(int i =0; i<size; i++)
		{
			windowsum=windowsum+users[i];
		}
		System.out.println("Sum of First three users :"+windowsum);
		int average = windowsum/size;
		System.out.println("Average of first three users :"+average);
		
		for(int i=0;i<users.length-size;i++)
		{
			windowsum=windowsum-users[i];//60-10=50,90-20=70,120-30=90,150-40=110
			windowsum=windowsum+users[i+size];//50+40=90,70+50=120,90+60=150,110+70=180
			System.out.println("\nSum of Each Sliding Window of Users with size :"+windowsum);
			average=windowsum/size;
			System.out.println("Average of each sliding window of users with size :"+average);
		}
		
		sc.close();
	}

}
