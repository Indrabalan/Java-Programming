package com.app.methodReferance;


import java.util.function.*;
public class Exercise1 {
	
	
	public static void printMessage(String message) {
		System.out.println(message);
	}
	
	public static void main(String[] args) {
		
		Consumer<String> print  = Exercise1::printMessage;
		
		print.accept("Welcome to Java 8");
	}

}
