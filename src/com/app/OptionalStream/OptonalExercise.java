package com.app.OptionalStream;

import java.util.*;
import java.util.stream.Stream;

public class OptonalExercise {

	public static void main(String[] args) {

		List<Integer> numsList = Arrays.asList(11, 15, 7, 24, 31, 40);

		Integer res1 = numsList.stream().filter(n -> n % 2 == 0).findFirst().orElse(0);

		System.out.println(res1);

		Optional<Integer> res2 = numsList.stream().filter(n -> n % 2 == 0).findFirst();

		System.out.println(res2);

		List<Integer> numList1 = Arrays.asList(10, 15, 20, 25, 30);

		Optional<Integer> res3 = numList1.stream().filter(n -> n > 18).findFirst().map(n -> n * n);

		System.out.println(res3.orElse(0));

		// find First even num

		List<Integer> numbers = Arrays.asList(5, 7, 9, 11);

		Optional<String> res4 = numbers.stream().filter(n -> n % 2 == 0).findFirst().map(String::valueOf);

		System.out.println(res4.orElseGet(() -> "No Even numbers found"));

		// greater then 20

		Optional<String> numbers1 = Optional.of(25).filter(n -> n > 20).map(String::valueOf);

		System.out.println(numbers1.orElse("Invaild number"));

		// optional + Stream

		List<String> numbersList = Arrays.asList("10", "abc", "30", "40");

		Optional<Integer> res5 = numbersList.stream()
		        .filter(n -> {
		            try {
		                return Integer.parseInt(n) > 20;
		            } catch (NumberFormatException e) {
		                return false;
		            }
		        })
		        .map(Integer::parseInt)
		        .findFirst();

		System.out.println(res5);

	}

}
