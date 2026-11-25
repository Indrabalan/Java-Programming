package com.app.test;

import java.util.*;
import java.util.stream.Collectors;

public class Test1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30, 35, 40, 45);

		List<Integer> result = numbers.stream().filter(num->num%2==0).map(num -> num * num).sorted(Comparator.reverseOrder()).collect(Collectors.toList());

		System.out.println(result);

	}

}
