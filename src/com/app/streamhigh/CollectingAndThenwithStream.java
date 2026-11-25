package com.app.streamhigh;

import java.util.*;
import java.util.stream.Collectors;

public class CollectingAndThenwithStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> names = Arrays.asList("Raj", "Kumar", "Priya");

		List<String> listNames = names.stream().collect(Collectors.collectingAndThen(Collectors.toList(),Collections::unmodifiableList));

		System.out.println(listNames);

	}

}
