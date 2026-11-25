package com.app.streamApi;

import java.util.*;

public class Exercise8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50, 60, 70);

		numbers.stream().skip(2).limit(3).forEach(System.out::println);

	}

}
