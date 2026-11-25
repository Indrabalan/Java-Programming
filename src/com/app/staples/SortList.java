package com.app.staples;

import java.util.*;
import java.util.stream.Collectors;

public class SortList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> numbers = Arrays.asList(40, 10, 30, 20, 50);

		List<Integer> sortedNum = numbers.stream().sorted().collect(Collectors.toList());

		System.out.println(sortedNum);

	}

}
