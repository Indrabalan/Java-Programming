package com.app.StringBased;

import java.util.Arrays;

public class CountWords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String text = "Java is powerful";
		
		Long count = Arrays.stream(text.split("\\s")).count();
		System.out.println(count);

	}

}
