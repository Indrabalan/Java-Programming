package com.app.optional;

import java.util.Optional;

public class Exercise7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Optional<String> name1 = Optional.empty();

		// name1.orElseThrow(() -> new RuntimeException("Name not found"));

		System.out.println(name1.orElseThrow(() -> new RuntimeException("Name not found")));

	}

}
