package com.app.staples;

import java.util.*;
import java.util.stream.Collectors;

public class RemoveDuplicateList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Remove duplicate elements from a list ");

		List<Integer> numbers = Arrays.asList(10, 20, 10, 30, 20, 40, 50,50);
		
		 List<Integer> numList =  numbers.stream().distinct().collect(Collectors.toList());
		 
		 System.out.println(numList);

	}

}
