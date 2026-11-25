package com.app.collectors;

import java.util.*;
import java.util.stream.*;

public class CollectorsCounting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> names = Arrays.asList("Java", "Spring", "Hibernate", "Python");

		long count1 = names.stream().collect(Collectors.counting());

		System.out.println(count1);

		long count2 = names.stream().count();

		System.out.println(count2);

		List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50, 60, 70, 80, 90);

//			long count3 = numbers.stream().filter(n -> n > 40).count();

		Long count3 = numbers.stream().filter(n -> n > 40).collect(Collectors.counting());

		System.out.println(count3);
	}

}
