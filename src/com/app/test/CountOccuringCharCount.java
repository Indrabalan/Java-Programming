package com.app.test;

import java.util.stream.Collectors;

public class CountOccuringCharCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String text = "Programming";

		text.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet()
				.stream().forEach(n -> {
					System.out.println(n.getKey() + " = " + n.getValue());
				});
	}

}
