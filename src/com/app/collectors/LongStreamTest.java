package com.app.collectors;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

public class LongStreamTest {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

		long total = LongStream.rangeClosed(1, 5).sum();

		System.out.println(total);

		// Double

		double sum = DoubleStream.of(10.5, 20.5, 30.5, 40.5, 50.5).sum(); // 2. sum

		OptionalDouble avg = DoubleStream.of(10.5, 20.5, 30.5, 40.5, 50.5).average(); // 3. average

		System.out.println("Sum     = " + sum); // 4. print both
		System.out.println("Average = " + avg.getAsDouble());

	}

}
