package com.app.streamApi;

import java.util.*;

public class Exercise6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> numbers = Arrays.asList(50, 10, 40, 20, 30);
		
		numbers.stream().sorted().forEach(System.out::println);

	}

}
