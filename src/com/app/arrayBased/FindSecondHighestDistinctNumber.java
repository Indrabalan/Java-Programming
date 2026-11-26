package com.app.arrayBased;

import java.util.Arrays;

public class FindSecondHighestDistinctNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] numbers = { 10, 40, 20, 50, 20 };

		int a = Arrays.stream(numbers).distinct().skip(1).findFirst().orElse(0);

		System.out.println(a);

	}

}
