package com.app.arrayBased;

import java.util.Arrays;
import java.util.IntSummaryStatistics;

public class FindSumAndAverage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] numbers = {10,20,30};
		
		
		 int sum = Arrays.stream(numbers).sum();
		 
		 System.out.println(sum);
		 
		 double avg = Arrays.stream(numbers).average().orElse(0);
		 System.out.println(avg);
		 
		 IntSummaryStatistics stats = Arrays.stream(numbers).summaryStatistics();
		 
		 System.out.println(stats.getAverage());

	}

}
