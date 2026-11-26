package com.app.StringBased;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "Indran";

		String reversed = new StringBuilder(str).reverse().toString();

		System.out.println(reversed);

		String reverse = IntStream.range(0, str.length()).mapToObj(n -> str.charAt(str.length() - 1 - n))
				.map(String::valueOf).collect(Collectors.joining());
		
		System.out.println(reverse);

	}

}
