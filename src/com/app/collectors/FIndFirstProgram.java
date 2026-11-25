package com.app.collectors;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FIndFirstProgram {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(5, 10, 15, 20, 25, 30);

		Optional<Integer> result = numbers.stream().filter(n -> n > 20).findFirst();

		result.ifPresent(System.out::println);

		// findANy

		List<Integer> numbers1 = Arrays.asList(10, 15, 20, 25, 30, 35);

		Integer result2 = numbers1.stream().filter(n -> n > 20).findAny().orElse(-1);

		System.out.println(result2);

		
		
		List<Integer> numbers2 = Arrays.asList(5, 10, 15, 20, 25);

		numbers2.parallelStream().forEach(System.out::print);          // e.g. 3 5 4 1 2 (random order)
		System.out.println();
		numbers2.parallelStream().filter(n->n>10).forEachOrdered(System.out::print); 
	}

}
