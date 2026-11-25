package com.app.OptionalStream;

import java.util.*;

public class Exercise3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> words = Arrays.asList("apple", "banana", "avocado", "orange");
		Optional<Integer> num = words.stream()
		        .map(String::toUpperCase)         
		        .filter(n -> n.startsWith("A"))    
		        .map(String::length)             
		        .findFirst();                      

		System.out.println(num);   

		
		String result = Optional.of("Java")
		        .orElse(getDefault());

		System.out.println(result);

	
	}

	static String getDefault() {
	    System.out.println("Default method called");
	    return "Unknown";
	}
}
