package com.app.StringBased;

import java.util.Arrays;
import java.util.Comparator;

public class FindLongestWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String text = "Java Spring Microservices";
  
		 String result =   Arrays.stream(text.split("\\s")).max(Comparator.comparingInt(String::length)).orElse("");
		 
		 
		 System.out.println(result);
	}
	

}
