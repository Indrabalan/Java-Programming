package com.app.streamApi;

import java.util.*;
import java.util.stream.*;

public class Exercise5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> names = Arrays.asList("indran", "ram", "kumar", "raj", "spring");

		List<String> result = names.stream().filter(str -> str.length() > 4).map(String::toUpperCase)
				.collect(Collectors.toList());
		
		System.out.println(result);
	}

}
