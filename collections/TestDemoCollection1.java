package com.collections;

import java.util.ArrayList;
import java.util.Collection;

// collection is a interface that is part of java collections framework which is used to represent the group of objects.

public class TestDemoCollection1 {

	public static void main(String[] args) {
		Collection<Integer> c1=new ArrayList<Integer>();
		c1.add(1);
		c1.add(2);
		c1.add(3);
		c1.add(4);
		
		System.out.println("Integer Related Data :"+c1);
		
		Collection<String> s1=new ArrayList<String>();
		s1.add("Sunil");
		s1.add("Reddy");
		s1.add("Software");
		s1.add("Java");
		
		System.out.println("String type of Data :"+s1);
	}

}
