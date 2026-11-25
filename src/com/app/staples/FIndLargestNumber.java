package com.app.staples;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.stream.*;

public class FIndLargestNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] numbers = { 10, 25, 5, 40, 30, 40, 15, 10, 25, 5, 10, 40, 1200, 23, 45, 78 ,89,78};

		int[] result = Arrays.stream(numbers).distinct().boxed().sorted(Comparator.reverseOrder()).limit(2)
				.mapToInt(Integer::valueOf).toArray();

		System.out.println(result[0]);
		System.out.println(result[1]);

		System.out.println("Find duplicate elements in an array");
		
		
		Arrays.stream(numbers).boxed().collect(Collectors.groupingBy(n->n,Collectors.counting())).entrySet().stream().filter(n->n.getValue()>1)
		.sorted(Map.Entry.comparingByKey()).forEach(n->System.out.println(n.getKey() + " =  " + n.getValue()));
		
		System.out.println("Find original value ");
		
		Arrays.stream(numbers).boxed().collect(Collectors.groupingBy(n->n,Collectors.counting())).entrySet().stream().filter(n->n.getValue()==1)
		.sorted(Map.Entry.comparingByKey()).forEach(n->System.out.println(n.getKey()));
		

	}

}
