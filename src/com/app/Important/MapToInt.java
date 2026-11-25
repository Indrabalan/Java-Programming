package com.app.Important;

import java.util.*;
import java.util.stream.*;

public class MapToInt {

	public static void main(String[] args) {

//		List<Integer> numbers = Arrays.asList(10, 20, 30, 40);
//
//		Integer total = numbers.stream().collect(Collectors.summingInt(Integer::intValue));
//
//		System.out.println(total);

		List<String> numbers = Arrays.asList("10", "20", "30", "40");

		int result = numbers.stream().mapToInt(Integer::parseInt).sum();

		System.out.println(result);

		// Reverse string

		String name = "Indran";

		String reserve = IntStream.range(0, name.length())
				.mapToObj(i -> name.charAt(name.length() - 1 - i))
				.map(String::valueOf).collect(Collectors.joining());

		System.out.println(reserve);
		
		char input[] = {'H','e','l','l','o'};
		
	String reve = 	IntStream.range(0,input.length)
		.mapToObj(i->input[input.length-1-i])
		.map(String::valueOf).collect(Collectors.joining());
	
	
	System.out.println(reve);

	}

}
