package com.collections;

import java.util.ArrayList;
import java.util.List;

// Merging the Two Sorted lists into a Single List and sort it.

public class TwoListsIntoSingleList {

	public static void main(String[] args) {
		
		List<Integer> list1=new ArrayList<>();
		
		list1.add(1);
		list1.add(3);
		list1.add(5);
		
		System.out.println("Elements in an List 1 :"+list1);
		
		List<Integer> list2 =new ArrayList<>();
		list2.add(2);
		list2.add(4);
		list2.add(6);
		
		System.out.println("Elements in an list2 :"+list2);
		
		int i=0;
		int j=0;
		
		List<Integer> result=new ArrayList<Integer>();
		
		while(i < list1.size() && j < list2.size())  // 0 < 3 =t  && 0 < 3 = t --> t | 1 < 3 =t && 0 < 3=t -->t | 1 < 3 = t && 1 < 3 = t --> t| 2 < 3 =t && 1 < 3=t|
		// 2 < 3 = t && 2 < 3 = t --> t
		{
			if(list1.get(i) < list2.get(j)) // 1 < 2 , 3 < 2, 3 < 4, 5 < 4, 5 < 6
			{
				result.add(list1.get(i));  // 1,2,3,4,5
				i++;
			}
			else
			{
				result.add(list2.get(j));
				j++;
			}
		}
		
		while(i < list1.size()) // 3 < 3
		{
			result.add(list1.get(i));
			i++;
		}
		while(j < list2.size()) // 2 < 3 
		{
			result.add(list2.get(j));
			j++;
		}
		System.out.println("Merged two sorted list into single list :"+result);
		
	}

}
