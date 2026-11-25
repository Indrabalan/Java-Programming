package com.app.supplier;


import java.util.function.*;
public class Exercise1 {

	
	public static void main(String arg[]) {
		
		Supplier<String> message = ()->"Welcome to  Jabv 8";
		
		System.out.println(message.get());
	}
}
