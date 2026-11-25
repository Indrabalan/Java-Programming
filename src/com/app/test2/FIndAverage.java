package com.app.test2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FIndAverage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> list = Arrays.asList(10, 20, 30, 40);

		double avg1 = list.stream().mapToInt(Integer::intValue).average().orElse(0.0);

		double avg2 = list.stream().collect(Collectors.averagingDouble(Integer::intValue));

		System.out.println(avg1);
		System.out.println(avg2);
		
		
		

	}

}
