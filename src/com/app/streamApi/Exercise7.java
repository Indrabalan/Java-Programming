package com.app.streamApi;

import java.util.*;

public class Exercise7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> numbers = Arrays.asList(10, 20, 10, 30, 20, 40);

		numbers.stream().distinct().sorted().forEach(System.out::println);
	}

}
