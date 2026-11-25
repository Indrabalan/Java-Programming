package com.app.methodReferance;

import java.util.function.*;

public class Exercise3 {

	public void printMessage(String message) {
		System.out.println(message);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Exercise3 obj = new Exercise3();

		Consumer<String> print = obj::printMessage;

		print.accept("Hello from instance method");
	}

}
