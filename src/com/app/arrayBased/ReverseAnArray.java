package com.app.arrayBased;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReverseAnArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String name = "Indran";

		String reversed1 = IntStream.range(0, name.length()).mapToObj(n -> name.charAt(name.length() - 1 - n))
				.map(String::valueOf).collect(Collectors.joining());
		
		System.out.println(reversed1);
		
		
		char[] name1 =  {'h','e','l','l','o'};
		
		char[] rever1 =  IntStream.range(0, name1.length).mapToObj(n->name1[name1.length-1-n]).map(String::valueOf)
				.collect(Collectors.joining()).toCharArray();
		
		System.out.println(rever1);

		int[] num = { 1, 2, 3, 4, 5 };

		String revered = IntStream.range(0, num.length).map(n -> num[num.length - 1 - n]).boxed().map(String::valueOf).collect(Collectors.joining());

		System.out.println(revered);
		
		
		
		int[] result = IntStream.range(0, num.length).map(n->num[num.length-1-n]).toArray();
		
		System.out.println(Arrays.toString(result));

	}

}
