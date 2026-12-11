package com.array;

import java.util.ArrayList;
import java.util.List;

// finding the missing number in the list.
public class MissingNumber {

	public static void main(String[] args) {
		List<Integer> l=new ArrayList<>();
		List<Integer> result=new ArrayList<>();
		
		l.add(10);
		l.add(12);
		l.add(15);
		l.add(18);
		l.add(19);
		l.add(20);
		
		System.out.println("Element in the List :"+l);
		System.out.println("Missing Number in List:");
		for(int i=l.get(0);i<l.get(l.size()-1);i++)
		{
			if(!l.contains(i))
			{
				result.add(i);
			}
		}
		System.out.println(result);
	}

}
