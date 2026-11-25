package com.app.streamApi;

import java.util.*;

public class Exercise18 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> list = Arrays.asList(2, 3, 4, 5);

		int multipl = list.stream().reduce(1, (a, b) -> a * b);

		System.out.println(multipl);
	}

}
