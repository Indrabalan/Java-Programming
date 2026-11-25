package com.app.test2;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DuplicateArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr1 = { 1, 2, 3, 4, 2, 5, 3, 6, 4 ,4};

		Integer[] arr = { 1, 2, 3, 4, 2, 5, 3, 6 };

		Arrays.stream(arr).collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet().stream()
				.filter(n -> n.getValue() > 1).map(Map.Entry::getKey).forEach(n -> {
					System.out.println(n);
				});

		List<Integer> duplicateList = Arrays.stream(arr).collect(Collectors.groupingBy(n -> n, Collectors.counting()))
				.entrySet().stream().filter(n -> n.getValue() > 1).map(Map.Entry::getKey).collect(Collectors.toList());

		System.out.println(duplicateList);

		List<Integer> listDupli = Arrays.stream(arr1).boxed()
				.collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet().stream()
				.filter(n -> n.getValue() > 1).map(Map.Entry::getKey).collect(Collectors.toList());

		System.out.println(listDupli);

		List<Integer> list = Arrays.asList(1, 2, 3, 4, 2, 5, 3,3,3, 6);

		List<Integer> duplicate = list.stream().collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet()
				.stream().filter(n -> n.getValue() > 1).map(Map.Entry::getKey).collect(Collectors.toList());

		System.out.println(duplicate);

		list.stream().collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet().stream()
				.filter(n -> n.getValue() > 1).forEach(n -> {
					System.out.println(n.getKey() + " = " + n.getValue());
				});
		
		Arrays.stream(arr1).boxed().collect(Collectors.groupingBy(n->n,Collectors.counting()))
		              .entrySet().stream().filter(n->n.getValue()>1).forEach(n->{
		            	  System.out.println(n.getKey()+":"+n.getValue());
		              });
	}

}
