package com.app.test;

import java.util.stream.*;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String name = "Indran";

		String reverse1 = IntStream.range(0, name.length()).mapToObj(n -> name.charAt(name.length() - 1 - n))
				.map(String::valueOf).collect(Collectors.joining());

		System.out.println(reverse1);

		char[] arr = { 'I', 'n', 'd', 'r', 'a', 'n' };

		char[] reverse2 = IntStream.range(0, arr.length).mapToObj(n -> arr[arr.length - 1 - n]).map(String::valueOf)
				.collect(Collectors.joining()).toCharArray();

		System.out.println(reverse2);

	}

}
