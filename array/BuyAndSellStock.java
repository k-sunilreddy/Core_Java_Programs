package com.array;

// Buying the stock at the day when price is low, sell on the day when it high.

public class BuyAndSellStock {

	public static void main(String[] args) {
		int [] arr= {7,1,5,3,6,4};
		
		//output : 5
		//leetcode problem : 121
		int maxprofit=0;
		for(int i=0;i<arr.length;i++) // outer loop is buying the stock
		{	
			for(int j=i+1;j<arr.length;j++) // inner loop is for selling the stock.
			{
				int profit=arr[j]-arr[i];
				//1-7=-6,5-7=-2,3-7=-4,6-7=-1,4-7=-3.
				//5-1=4,3-1=2,6-1=5,4-1=3.
				//3-5=-2,6-5=1,4-5=-1
				//6-3=3,4-3=1
				//4-6=-2.
				maxprofit=Math.max(maxprofit, profit);//0,4,5,
				
			}
			
		}
		System.out.println("Maximum Profit after selling stock is :"+maxprofit);
	}

}
