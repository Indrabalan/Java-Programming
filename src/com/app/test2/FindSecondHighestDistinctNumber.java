package com.app.test2;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class FindSecondHighestDistinctNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numList = Arrays.asList(10, 50, 30, 90, 90);


		
		Integer result2 =  numList.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
		
		System.out.println(result2);
		
		
		//Find second-lowest distinct number
		
		
		Integer result1 =numList.stream().sorted().skip(1).findFirst().get();
		
		System.out.println(result1);

	}

}
