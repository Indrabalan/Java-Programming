package com.app.staples;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Findmissingnumbersinanarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Find missing number

		int[] numbers = { 1, 2, 4, 6, 8, 10 };

		Set<Integer> set = Arrays.stream(numbers).boxed().collect(Collectors.toSet());
		
		System.out.println(set);
		
		int max = 10;
		
		IntStream.range(1,max).filter(n->!set.contains(n)).forEach(a->System.out.println(a));
		
		
		
		
		

	}

}
