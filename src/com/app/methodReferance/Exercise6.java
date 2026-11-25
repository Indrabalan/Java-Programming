package com.app.methodReferance;

import java.util.function.*;

public class Exercise6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Predicate<String> isEmpty = String::isEmpty;
		System.out.println(isEmpty.test(""));
		System.out.println(isEmpty.test("java"));

	}

}
