package com.app.supplier;
import java.util.function.*;
public class Exercise4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Supplier<String> getDefaultmessage = () -> "Welcome to our application";
		
		Supplier<Integer> getDefaultAge = () -> 25;
		
		System.out.println(getDefaultmessage.get());
		System.out.println(getDefaultAge.get());
		
	}

}
