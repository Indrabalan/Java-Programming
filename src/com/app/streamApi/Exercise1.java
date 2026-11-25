package com.app.streamApi;

import java.util.*;

public class Exercise1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> list = Arrays.asList(1, 12, 23, 41, 5);

		list.stream().filter(n -> n >= 20).forEach(System.out::println);

	}

}
