package com.app.function;


import java.util.function.*;
public class Test1 {

	public static void main(String[] args) {
		
		Function<String,String> convertToUpperCase = str -> str.toUpperCase();
		
		
		
		System.out.println(convertToUpperCase.apply("java spring boot"));
	}
}
