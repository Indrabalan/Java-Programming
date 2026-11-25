package com.app.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ColectorsAverageInt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> marks = Arrays.asList(70, 80, 90, 60, 100);

		Double result = marks.stream().collect(Collectors.averagingInt(n -> n));

		System.out.println(result);

	}

}
