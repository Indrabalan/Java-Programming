package com.app.optional;

import java.util.Optional;

public class Exercise10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// filter

		Optional<String> name1 = Optional.of("Indran");

		String result = name1.filter(str -> str.length() > 5).orElse("Unknown");

		System.out.println(result);

	}

}
