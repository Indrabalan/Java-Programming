package com.app.arrayBased;

import java.util.Arrays;
import java.util.stream.IntStream;

public class MoveZerosToEnd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] num = { 0, 1, 0, 3, 5 };

		int[] result = IntStream.concat(Arrays.stream(num).filter(n -> n != 0), Arrays.stream(num).filter(n -> n == 0))
				.toArray();

		System.out.println(Arrays.toString(result));

		int[] result1 = IntStream.concat(Arrays.stream(num).filter(n -> n == 0), Arrays.stream(num).filter(n -> n != 0))
				.toArray();
		
		System.out.println(Arrays.toString(result1));

	}

}
