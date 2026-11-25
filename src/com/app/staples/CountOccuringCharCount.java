package com.app.staples;

import java.util.stream.Collectors;

public class CountOccuringCharCount {

	public static void main(String arg[]) {

		System.out.println("Counting....");

		String str = "Programming";

		str.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet()
				.stream().forEach(n -> System.out.println(n.getKey() + " = " + n.getValue()));
	}

}
