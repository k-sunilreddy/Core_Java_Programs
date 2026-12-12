package com.array;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Finding a given word from the Array.

// Array = {Sunil, Reddy, Sai, Jaya, Murali, Pavan, Sisindri, Ramana, Reddy, Mahesh, 
// Arjun, Srinivas, Varma, Venkatesh, Kiran, Sai, Anusha, Sunil, Vijay, Charan, Alekhya}

// Word = Srinivas

// 
public class FindingAWordInArray {

	public static void main(String[] args) {
		
		List<String> names=Arrays.asList("Sunil", "Reddy", "Sai", "Jaya", "Murali", "Pavan", "Sisindri", "Ramana", "Reddy", "Mahesh", 
				"Arjun", "Srinivas", "Varma", "Venkatesh", "Kiran", "Sai", "Anusha", "Sunil", "Vijay", "Charan", "Alekhya");
		
		String targetword="Srinivas";
		
		Map<String ,Integer> word=new HashMap<>();
			
		for(int i=0;i<names.size();i++)
		{
			word.put(names.get(i), i);
		}
		
		if(word.containsKey(targetword))
		{
			System.out.println(targetword+ " is found at "+word.get(targetword)+" Index");
		}
		else {
			System.out.println(targetword+ " is not avaiable in the list");
		}
	}

}
