package com.collections;

import java.util.ArrayList;
import java.util.List;

// Find the largest element using collections

public class LargestElementUsingCollections {

	public static void main(String[] args) {
		
		List<Integer> largest=new ArrayList<>();
		
		largest.add(10);
		largest.add(30);
		largest.add(150);
		largest.add(20);
		largest.add(160);
		largest.add(190);
		largest.add(40);
		largest.add(100);
		
		int maxlargest=0;
		
		System.out.println("Elements in the list :"+largest);
		
		for(int i=0;i<largest.size();i++)
		{
			if(largest.get(i) > largest.get(maxlargest))
			{
				maxlargest=i;
			}
		}
		System.out.println("Largest ELement in an list "+ largest.get(maxlargest));

	}

}
