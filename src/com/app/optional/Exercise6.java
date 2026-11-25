package com.app.optional;

import java.util.*;

public class Exercise6 {

	public static String getDefault() {
		System.out.println("getDefaultName() called");

		return "Unknown";
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Optional<String> name1 = Optional.of("Indran");

		System.out.println(name1.orElse(getDefault()));
		System.out.println(name1.orElseGet(() -> getDefault()));

	}

}
