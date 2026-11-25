package com.app.streamApi;

import java.util.*;

public class Exercise20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<List<Integer>> list = Arrays.asList(

				Arrays.asList(1, 2, 3), Arrays.asList(4, 5), Arrays.asList(6, 7, 8)

		);

		list.stream().flatMap(List::stream).forEach(System.out::println);

	}

}
