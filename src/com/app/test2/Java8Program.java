package com.app.test2;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Java8Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// 1. Find the sum of all numbers

		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

		int sum = numbers.stream().mapToInt(Integer::intValue).sum();
		System.out.println(sum);

		// 2.Find the average of numbers

		Double average = numbers.stream().mapToInt(Integer::intValue).average().orElse(0);

		System.out.println(average);

		// 3.Find the sum of even numbers

		List<Integer> even = numbers.stream().filter(n -> n % 2 == 0).toList();

		System.out.println(even);

		int sumEven = even.stream().mapToInt(Integer::intValue).sum();

		System.out.println(sumEven);

		int sumOfEvenNumber = numbers.stream().filter(n -> n % 2 == 0).mapToInt(Integer::intValue).sum();

		System.out.println(sumOfEvenNumber);

		List<Integer> evenNumber = numbers.stream().filter(n -> n % 2 == 0).toList();
		List<Integer> oddNumber = numbers.stream().filter(n -> n % 2 != 0).toList();
		System.out.println("Even :" + evenNumber);
		System.out.println("Odd : " + oddNumber);

		Map<Boolean, List<Integer>> result = numbers.stream().collect(Collectors.partitioningBy(n -> n % 2 == 0));

		System.out.println(result.get(true));
		System.out.println(result.get(false));

		// 4. Find the sum of squares of even numbers

		int evenSquares = numbers.stream().filter(n -> n % 2 == 0).mapToInt(n -> n * n).sum();

		System.out.println(evenSquares);

		// 5.Find the maximum and minimum

		int max = numbers.stream().max(Integer::compareTo).orElse(0);
		int min = numbers.stream().min(Integer::compareTo).orElse(0);

		System.out.println("Max :" + max + " = " + "Min :" + min);

		Double avg = numbers.stream().mapToInt(Integer::intValue).average().orElse(0);

		System.out.println(avg);

		IntSummaryStatistics result1 = numbers.stream().collect(Collectors.summarizingInt(n -> n));

		System.out.println(result1.getAverage());
		System.out.println(result1.getSum());
		System.out.println(result1.getCount());
		System.out.println(result1.getMax());
		System.out.println(result1.getMin());

		// 6.Count the frequency of each element

		List<Integer> numbers1 = Arrays.asList(1, 2, 2, 3, 3, 3, 4, 4, 4, 4);

		Map<Integer, Long> frequency = numbers1.stream().collect(Collectors.groupingBy(n -> n, Collectors.counting()));

		System.out.println(frequency);

		List<String> names = Arrays.asList("java", "spring", "java", "kafka", "spring", "java");

		Map<String, Long> fred = names.stream().collect(Collectors.groupingBy(n -> n, Collectors.counting()));

		System.out.println(fred);

		String text = "indran";

		Map<Character, Long> freqTest = text.chars().mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(n -> n, Collectors.counting()));

		System.out.println(freqTest);

		// 7. Convert strings to uppercase

		List<String> upperList = names.stream().map(String::toUpperCase).collect(Collectors.toList());

		System.out.println(upperList);

		// 8. Check if any number is greater than 50
		List<Integer> numbersList = Arrays.asList(10, 25, 40, 55, 60, 30);

		List<Integer> res = numbersList.stream().filter(n -> n > 50).toList();

		System.out.println(res);

		// 9. Sort strings by length (ascending)

		List<String> namesList1 = Arrays.asList("spring", "java", "kafka", "docker", "sql");

		List<String> res1 = namesList1.stream().sorted(Comparator.comparing(String::length)).toList();

		System.out.println(res1);

		// 10. Sort strings by length (descending)

		List<String> rever = namesList1.stream().sorted(Comparator.comparing(String::length).reversed()).toList();

		System.out.println(rever);

		// 11. Remove duplicate elements

		List<Integer> numbers2 = Arrays.asList(1, 2, 2, 3, 3, 3, 4, 5, 5);

		List<Integer> removeDuplicate = numbers2.stream().distinct().toList();

		System.out.println(removeDuplicate);

//	   /12. Join a list of strings with commas

		List<String> names1 = Arrays.asList("java", "spring", "kafka", "docker");

		String joined = names1.stream().collect(Collectors.joining(","));

		System.out.println(joined);

		// 14. Sort a Map by values

		Map<String, Integer> map = new HashMap<>();

		map.put("java", 50);
		map.put("spring", 30);
		map.put("kafka", 40);
		map.put("docker", 20);

		Map<String, Integer> sorted1 = map.entrySet().stream().sorted(Map.Entry.comparingByValue())
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (a, b) -> a, LinkedHashMap::new));

		System.out.println(sorted1);

		// 15. Find the most frequently occurring element

		List<Integer> numbers3 = Arrays.asList(1, 2, 2, 3, 3, 3, 4, 4);

		numbers3.stream().collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet().stream()
				.max(Map.Entry.comparingByValue()).ifPresent(e -> System.out.println(e.getKey() + "=" + e.getValue()));

		// 16. Move all zeroes to the beginning

		List<Integer> numbers4 = Arrays.asList(1, 0, 3, 0, 5, 0, 7);

		List<Integer> resullt = Stream
				.concat(numbers4.stream().filter(n -> n == 0), numbers4.stream().filter(n -> n != 0)).toList();

		System.out.println(resullt);

	}

}
