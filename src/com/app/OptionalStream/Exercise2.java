package com.app.OptionalStream;

import java.util.*;

public class Exercise2 {

	public static void main(String[] args) {

		List<String> words = Arrays.asList("Java", "","", "Spring", "Boot");

		int num = words.stream().filter(n -> !n.isEmpty()).findFirst().flatMap(n -> Optional.of(n.length())).orElse(0);

		System.out.println(num);

	}
}
