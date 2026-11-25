package com.app.optional;

import java.util.Optional;

public class Exercise8 {

	public static void main(String[] args) {

		Optional<String> name1 = Optional.of("Indran");

		String result = name1.map(String::toUpperCase).orElse("Unknown");

		System.out.println(result);
	}

}
