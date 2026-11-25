package com.app.methodReferance;

import java.util.function.*;

public class Exercise4 {

	public String convertToUpperCase(String str) {

		return str.toUpperCase();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Exercise4 obj = new Exercise4();

		Function<String, String> upperCaseFunction = obj::convertToUpperCase;

		// upperCaseFunction.apply("java spring boot");

		System.out.println(upperCaseFunction.apply("java spring boot"));

	}

}
