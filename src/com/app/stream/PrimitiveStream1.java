package com.app.stream;

import java.util.*;
import java.util.stream.IntStream;

public class PrimitiveStream1 {

	public static void main(String[] args) {

		List<Integer> numList = Arrays.asList(10, 20, 30, 40, 50);

		int result = numList.stream().mapToInt(n -> n).sum();

		System.out.println(result);

		IntStream num1 = IntStream.range(1, 5);

		num1.forEach(System.out::println);

		IntStream num2 = IntStream.rangeClosed(1, 5);

		num2.forEach(System.out::println);

		int num3 = IntStream.range(1, 6).sum();

		System.out.println(num3);

		OptionalDouble num4 = IntStream.range(1, 6).average();

		System.out.println(num4);

		OptionalInt num5 = 	IntStream.range(1, 6).max();
		
		OptionalInt num6 = 	IntStream.range(1, 6).min();
		
		System.out.println("Max : "+num5+" : "+"Min : "+num6);

	}

}
