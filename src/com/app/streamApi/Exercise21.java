package com.app.streamApi;

import java.util.*;

public class Exercise21 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<List<Integer>> list = Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(4, 5), Arrays.asList(6, 7, 8)

		);

		list.stream().map(L->L).forEach(System.out::println);
		list.stream().flatMap(List::stream).forEach(System.out::println);

	}

}
