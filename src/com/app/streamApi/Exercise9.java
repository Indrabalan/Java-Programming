package com.app.streamApi;

import java.util.*;

public class Exercise9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30, 35, 40);
		
		long count = numbers.stream().filter(num->num > 20).count();
		
		System.out.println(count);
		
		
	}

}
