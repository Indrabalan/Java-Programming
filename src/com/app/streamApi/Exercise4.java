package com.app.streamApi;

import java.util.*;

public class Exercise4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> names = Arrays.asList("indran", "ram", "kumar", "raj", "spring");

		names.stream().filter(str -> str.length() > 4).map(String::toUpperCase).forEach(System.out::println);

	}

}
