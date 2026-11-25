package com.app.optional;

import java.util.*;

public class Exercise2 {

	public static void main(String[] args) {

		Optional<String> name1 = Optional.of("Indran");
		Optional<String> name2 = Optional.ofNullable(null);

		if (name1.isPresent()) {
			System.out.println(name1.get());
		}

		if (name2.isPresent()) {
			System.out.println(name2.get());
		}

		else {
			System.out.println("Name2 is empty");
		}

	}

}
