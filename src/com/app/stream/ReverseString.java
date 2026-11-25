package com.app.stream;

import java.util.stream.*;

public class ReverseString {

	public static void main(String arg[]) {

		String name = "Indran";

		String r1 = IntStream.range(0, name.length()).mapToObj(n -> name.charAt(name.length() - 1 - n))
				.map(String::valueOf).collect(Collectors.joining());

		System.out.println(r1);

		char[] name1 = { 'H', 'e', 'l', 'l', 'o' };

		String r2 = IntStream.range(0, name1.length).mapToObj(n -> name1[name1.length - 1 - n]).map(String::valueOf)
				.collect(Collectors.joining());

		System.out.println(r2);

	}

}
