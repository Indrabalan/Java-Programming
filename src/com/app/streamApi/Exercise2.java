package com.app.streamApi;

import java.util.*;

public class Exercise2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> list = Arrays.asList(10, 15, 20, 25, 30);

		list.stream().filter(num -> num > 20).forEach(System.out::println);

	}

}
