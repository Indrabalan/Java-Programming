package com.app.stream;

import java.util.*;
import java.util.stream.IntStream;

public class IntSummaryStatisticsExercise {

	public static void main(String args[]) {

		int[] numbers = { 10, 25, 30, 45, 50 };

		IntSummaryStatistics result = IntStream.of(numbers).summaryStatistics();

		System.out.println("Count : " + result.getCount());

		System.out.println("Sum : " + result.getSum());

		System.out.println("Min : " + result.getMin());

		System.out.println("Max : " + result.getMax());

		System.out.println("Average : " + result.getAverage());

	}

}
