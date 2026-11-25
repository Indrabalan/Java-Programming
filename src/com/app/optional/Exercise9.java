package com.app.optional;

import java.util.Optional;

public class Exercise9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Optional<String> name1 = Optional.ofNullable(null);

		String result = name1.map(String::toUpperCase).orElse("Unknown");

		System.out.println(result);

	}

}
