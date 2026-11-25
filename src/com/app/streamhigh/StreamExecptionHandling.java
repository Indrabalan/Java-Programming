package com.app.streamhigh;

import java.util.*;

public class StreamExecptionHandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> values = Arrays.asList("10", "20", "abc", "30");

		int a = values.stream().filter(s -> s.matches("\\d+")).mapToInt(Integer::parseInt).sum();

		System.out.println(a);

	}

}
