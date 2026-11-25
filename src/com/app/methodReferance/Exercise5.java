package com.app.methodReferance;

import java.util.function.*;

public class Exercise5 {
	public static void main(String[] args) {

		Function<String, String> toupperCase = String::toUpperCase;

		System.out.println(toupperCase.apply("java spring boot"));
	}

}
