package com.collections;

import java.util.ArrayList;
import java.util.List;

// finding the second largest element from a list using collections.

public class SecondLargestElementUsingCollection {

	public static void main(String[] args) {
		List<Integer> list=new ArrayList<>();
		
		list.add(30);
		list.add(90);
		list.add(20);
		list.add(10);
		list.add(130);
		list.add(100);
		list.add(120);
		list.add(40);
		list.add(150);
		list.add(100);
		list.add(110);

		System.out.println("Elements in the list :"+list); // [30, 90, 20, 10, 130, 100, 120, 40, 150, 100, 110]
		int firstlargest=0;
		int secondlargest=0;
		for(int i=0;i<list.size();i++)
		{
			if(list.get(i) > list.get(firstlargest))
			{
				
				secondlargest=firstlargest;
				firstlargest=i;
			}
			else if(list.get(i) > list.get(secondlargest) && list.get(i)!=list.get(firstlargest))
			{
				secondlargest=i;
			}
			
		}
		System.out.println("Second Largest Element in an Array List :"+list.get(secondlargest));
	}

}
