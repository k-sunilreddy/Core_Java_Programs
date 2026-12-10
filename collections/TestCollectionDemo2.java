package com.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

// create a class and create an object for ArrayList using Upcasting 
// add Integer elements into array list then iterate the elements while iterating 
// find the count of even numbers and odd numbers
public class TestCollectionDemo2 {

	public static void main(String[] args) {
		
		List<Integer> l=new ArrayList<>();
		
		l.add(1);
		l.add(2);
		l.add(3);
		l.add(4);
		l.add(5);
		l.add(6);
		l.add(7);
		l.add(8);
		l.add(9);
		
		int even_numbers=0;
		int odd_numbers=0;
		
		/// iterating element using for each loop
		/*
		 * for(Integer num:l) 
		 * { 
		 * 		if(num%2 ==0) 
		 * 		{ 
		 * 			even_numbers++; 
		 * 		} 
		 * 		else 
		 * 		{ 
		 * 			odd_numbers++;
		 * 		} 
		 * }
		 */
		
		/// iterating elements using iterator.
		
		Iterator<Integer> itr=l.iterator();
		
		while(itr.hasNext())
		{
			Integer num=itr.next();
			
			if(num%2 ==0)
			{
				even_numbers++;
			}
			else
			{
				odd_numbers++;
			}
		}
		
		System.out.println("Count of Even Numbers :"+even_numbers);
		System.out.println("Count of Odd Numbers :"+odd_numbers);
		
	}

}
