package com.app.optional;

import java.util.Optional;

public class Exercise3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Optional<String> name1 = Optional.of("Indran");

		name1.ifPresent(value -> System.out.println(value));

	}

}
