package com.app.ListofStringsprograms;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Findlongeststring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> list = Arrays.asList("Java", "Spring", "Microservices");
		
		
		 String longString =  list.stream().max(Comparator.comparingInt(String::length)).orElse("");
		 
		 System.out.println(longString);

	}

}
