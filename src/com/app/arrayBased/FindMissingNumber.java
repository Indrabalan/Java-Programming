package com.app.arrayBased;

import java.util.Arrays;
import java.util.stream.IntStream;

public class FindMissingNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] num = { 1, 2, 3, 5, 6 };

		int missingNum = IntStream.rangeClosed(0, num.length+1).sum() - Arrays.stream(num).sum();

		System.out.println(missingNum);

	}

}
