package com.app.optional;

import java.util.*;
import java.util.stream.IntStream;

public class OptionalInt1 {

	public static void main(String arg[]) {

		int[] numbers = { 10, 25, 5, 40, 15 };

		OptionalInt minResult = IntStream.of(numbers).min();

		System.out.println("min : " + minResult.getAsInt());

		OptionalInt maxResult = IntStream.of(numbers).max();

		System.out.println("Max : " + maxResult.getAsInt());

	}

}
