package com.app.arrayBased;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] num = { 1, 2, 2, 3, 3 };

		List<Integer> originalValue = Arrays.stream(num).boxed().distinct().collect(Collectors.toList());

		System.out.println(originalValue);

	}

}
