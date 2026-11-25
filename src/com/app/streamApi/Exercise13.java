package com.app.streamApi;

import java.util.*;

public class Exercise13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> list = Arrays.asList(10, 20, 30, 40, 50);

		boolean result = list.stream().allMatch(n -> n > 9);

		System.out.println(result);
	}

}
