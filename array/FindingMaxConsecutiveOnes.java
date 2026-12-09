package com.array;

public class FindingMaxConsecutiveOnes {

	public static void main(String[] args) {
		int []values= {1,1,0,1,1,1};
		
		int count=0;
		int maxcount=0;
		
		for(int value:values)
		{
			if(value == 1)
			{
				count++;
				maxcount=Math.max(count, maxcount);
			}
			else
			{
				count=0;
			}
		}
		System.out.println("Maximum Cosecutive Ones are :"+maxcount);

	}

}
