package com.app.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CollectorsCountingWithChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> names = Arrays.asList("Indran", "Arun", "Rahul", "Anitha", "Karthik", "Raj");

		Long result = names.stream().filter(n -> n.toCharArray().length > 5).collect(Collectors.counting());

		System.out.println(result);

	}

}
