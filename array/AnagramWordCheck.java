package com.array;

import java.util.Arrays;

public class AnagramWordCheck {

	public static void main(String[] args) {
		String str1 = "listen";
        String str2 = "silent";

        // Converting strings into character arrays
        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();

        // Sorting both character arrays
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        // Comparing both arrays
        if(Arrays.equals(arr1, arr2)) {
            System.out.println("Given Strings are Anagrams");
        }
        else {
            System.out.println("Given Strings are Not Anagrams");
        }

	}

}
