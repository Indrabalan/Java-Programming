package com.app.supplier;

import java.util.function.*;
public class Exercise5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Supplier<String> getDefaultUsername = ()->"Guest";
		
		System.out.println(getDefaultUsername.get());
		System.out.println(getDefaultUsername.get());
		System.out.println(getDefaultUsername.get());
	}

}
