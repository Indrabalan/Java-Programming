package com.app.streamhigh;

import java.util.stream.*;
import java.util.*;

public class JoiningwithStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> names = Arrays.asList("Raj", "Kumar", "Priya");

		String ns = names.stream().collect(Collectors.joining(","));

		System.out.println(ns);

		//List<String> ns1 = names.stream().collect(Collectors.toList());
		
		String result = names.stream()
				.collect(Collectors.joining(", ", "Names: [", "]"));
		
		System.out.println(result);
	}

}
