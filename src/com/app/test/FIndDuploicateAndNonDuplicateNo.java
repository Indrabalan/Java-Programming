package com.app.test;

import java.util.*;
import java.util.List;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class FIndDuploicateAndNonDuplicateNo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> listNum = Arrays.asList(1, 2, 3, 2, 3, 2, 3, 4, 5, 2, 4, 6, 9, 10, 7, 9);

		// print only duplicate values

		List<Integer> duplicateNo = listNum.stream().collect(Collectors.groupingBy(n -> n, Collectors.counting()))
				.entrySet().stream().filter(n -> n.getValue() > 1).map(Map.Entry::getKey).collect(Collectors.toList());

		System.out.println(duplicateNo);

		// print UniqueNum

		List<Integer> uniqueNo = listNum.stream().collect(Collectors.groupingBy(n -> n, Collectors.counting()))
				.entrySet().stream().filter(n -> n.getValue() == 1).map(Map.Entry::getKey).collect(Collectors.toList());

		System.out.println(uniqueNo);

		// duplicate count i want

		listNum.stream().collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet().stream()
				.filter(n -> n.getValue() > 1).forEach(n -> {
					System.out.println(n.getKey() + " =  " + n.getValue());
				});

		List<Entry<Integer, Long>> duplicateCount = listNum.stream()
				.collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet().stream()
				.filter(n -> n.getValue() > 1).collect(Collectors.toList());

		System.out.println(duplicateCount);

	}

}
