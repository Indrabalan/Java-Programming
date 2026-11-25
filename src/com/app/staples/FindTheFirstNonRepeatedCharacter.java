package com.app.staples;

import java.util.*;
import java.util.stream.*;

public class FindTheFirstNonRepeatedCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "PythonPJavaqq";
		System.out.println("Find the first non-repeated character");
		str.chars().mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(n -> n, LinkedHashMap::new, Collectors.counting())).entrySet().stream()
				.filter(n -> n.getValue() == 1).skip(0).map(n -> n.getKey()).findFirst().ifPresent(System.out::println);

		System.out.println("Find the first repeated character");

		str.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(n -> n,LinkedHashMap::new , Collectors.counting())).entrySet()
				.stream().filter(n -> n.getValue() > 1).skip(2).map(n -> n.getKey()).findFirst()
				.ifPresent(System.out::println);

	}

}
