package com.app.optional;

import java.util.Optional;

public class Exercise4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Optional<String> name1 = Optional.ofNullable(null);
		// name1.orElse("Unknown");
		System.out.println(name1.orElse("Unknown"));

	}

}
