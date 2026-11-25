package com.app.collectors;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Range {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		IntStream.range(1, 5).forEach(n -> {
			System.out.println(n);
		});

		IntStream.rangeClosed(1, 5).forEach(n -> {
			System.out.println(n);
		});

		// boxed

		List<Integer> result = IntStream.rangeClosed(1, 10).boxed().collect(Collectors.toList());
		
		System.out.println(result);

	}

}
