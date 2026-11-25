package com.app.staples;

import java.util.*;

import java.util.stream.*;

public class CountWords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "java spring java python spring java";

		Arrays.stream(str.split("\\s+"))
				.collect(Collectors.groupingBy(n -> n, LinkedHashMap::new, Collectors.counting()))
				.forEach((key, value) -> {
					System.out.println(key + "=" + value);
				});
	}

}
