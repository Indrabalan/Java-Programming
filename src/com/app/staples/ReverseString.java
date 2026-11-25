package com.app.staples;

import java.util.*;
import java.util.stream.*;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String name = "Indran";
		
		sysout

		String reverse = IntStream.range(0, name.length()).mapToObj(n -> name.charAt(name.length() - 1 - n))
				.map(String::valueOf).collect(Collectors.joining());

		System.out.println(reverse);

		// if input character with array how to reverse

		char[] names = { 'H', 'e', 'l', 'l', 'o' };

		String reve = IntStream.range(0, names.length).mapToObj(n -> names[names.length - 1 - n]).map(String::valueOf)
				.collect(Collectors.joining());

		System.out.println(reve);

		// okay, but i want output same array formate with reverse

		char[] reverseArray = IntStream.range(0, names.length).mapToObj(n -> names[names.length - 1 - n])
				.map(String::valueOf).collect(Collectors.joining()).toCharArray();

		System.out.println(reverseArray);

		System.out.println("Without build mothd revers string : ");

		String car = "Tesla";
		StringBuilder sb = new StringBuilder();
		for (int i = car.length() - 1; i >= 0; i--) {

			sb.append(car.charAt(i));

		}

		System.out.println(sb);
	}

}
