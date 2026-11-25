package com.app.streamhigh;

import java.util.*;

public class ReduceWIthStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(2, 3, 4, 5);

		int result = numbers.stream().reduce(Integer.MIN_VALUE, Integer::max);
		
		
		System.out.println(result);
		
		List<Integer> numbers1 = Arrays.asList(12, 7, 25, 3);
		
	   int res = numbers1.stream().reduce(Integer::max).orElse(0);
	   
	   System.out.println(res);

	}

}
