package com.app.staples;

import java.util.*;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class FIndDuplicateAndCount {

	public static void main(String args[]) {

		// Find the value and print

		List<Integer> listNum = Arrays.asList(1, 2, 3, 2, 3, 2, 3, 4, 5, 2, 4, 6, 9);

		Map<Object, List<Integer>> printValue = listNum.stream()
				.collect(Collectors.groupingBy(n -> n, Collectors.toList()));

		System.out.println(printValue);

		// find duplicate value and print

		Set<Integer> setNum = new HashSet<>();
		List<Integer> duplicateNum = listNum.stream().filter(n -> !setNum.add(n)).distinct().sorted()
				.collect(Collectors.toList());
		System.out.println(duplicateNum);

		// Remove duplicate and print original values
		Set<Integer> setNum1 = new HashSet<>();
		List<Integer> printOriginal = listNum.stream().filter(n -> setNum1.add(n)).collect(Collectors.toList());

		System.out.println(printOriginal);

		// print repeated count

		Map<Object, Long> numCount = listNum.stream().collect(Collectors.groupingBy(n -> n, Collectors.counting()));

		System.out.println(numCount);

		// only count duplicate
System.out.println("No duplicate");
		List<Entry<Integer, Long>> list = listNum.stream().collect(Collectors.groupingBy(n -> n, Collectors.counting()))
				.entrySet().stream().filter(entry -> entry.getValue() > 1).collect(Collectors.toList());

		// System.out.println(list);

		// if list num string i want find duplicate count

		List<String> numberList = Arrays.asList("1", "2", "3", "4", "5", "2", "3", "4", "6", "5", "5", "7", "8");

		Map<String, Long> result = numberList.stream().collect(Collectors.groupingBy(n -> n, Collectors.counting()));

		System.out.println(result);

		System.out.println("String print only duplicate values count");

		numberList.stream().collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet().stream()
				.filter(entry -> entry.getValue() > 1)
				.forEach(entry -> System.out.println(entry.getKey() + " = " + entry.getValue()));

		List<String> listNum2 = numberList.stream().collect(Collectors.groupingBy(n -> n, Collectors.counting()))
				.entrySet().stream().filter(entry -> entry.getValue() > 1).map(Map.Entry::getKey)
				.collect(Collectors.toList());

		System.out.println(listNum2);
		
		
		

	}

}
