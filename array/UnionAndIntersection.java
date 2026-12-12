package com.array;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

// finding the Union and Intersection of Elements of two sorted arrays.

public class UnionAndIntersection {

	public static void main(String[] args) {
		
		List<Integer> listA=new ArrayList<>(List.of(1,2,3,4,5));
		List<Integer> listB=new ArrayList<Integer>(List.of(3,4,5,6,7));
		
		System.out.println("Elements in List A :"+listA);
		System.out.println("Elements in List B :"+listB);
		
		// finding the intersection of elements (comman elements) from both arrays.
		Set<Integer> intersection=new HashSet<>(listA);
		
		intersection.retainAll(listB); // keeps the elements that are matched in the another specified collection.
		
		System.out.println("Distinct Comman Elements in both arrays (Intersection) :"+intersection);
		
		Set<Integer> union=new HashSet<Integer>(listA);
		union.removeAll(listB);
		union.addAll(listB);
		
		System.out.println("All Distinct Elements from both arrays (union) :" +union);
		
	}

}
