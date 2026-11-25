package com.app.streamApi;

import java.util.*;

public class Exercise3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> list = Arrays.asList("indran", "java", "spring");

		list.stream().map(str -> str.toUpperCase()).forEach(System.out::println);

	}

}
