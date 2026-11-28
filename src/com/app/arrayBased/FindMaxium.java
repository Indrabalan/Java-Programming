package com.app.arrayBased;

import java.util.Arrays;
import java.util.*;

public class FindMaxium {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] num = { 10, 20, 50, 30 };

		int max = Arrays.stream(num).max().orElse(0);

		System.out.println(max);

		int min = Arrays.stream(num).min().orElse(0);

		System.out.println(min);

		IntSummaryStatistics stats = Arrays.stream(num).summaryStatistics();

		System.out.println(stats.getMax());
		
		System.out.println(stats.getMin());
		
		
		double avg = Arrays.stream(num).average().orElse(0.0);
		
		System.out.println(avg);
	}

}
