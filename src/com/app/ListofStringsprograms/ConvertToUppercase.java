package com.app.ListofStringsprograms;

import java.util.Arrays;
import java.util.List;

public class ConvertToUppercase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> list = Arrays.asList("java", "spring");

		List<String> upper = list.stream().map(String::toUpperCase).toList();
		
		System.out.println(upper);

	}

}
