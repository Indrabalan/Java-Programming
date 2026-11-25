package com.app.stream;

import java.util.*;
import java.util.stream.Collectors;

public class CollectorsToSet2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> skills = Arrays.asList("Java", "Spring Boot", "Kafka", "Docker", "MongoDB");

		String result = skills.stream().collect(Collectors.joining(", "));

		System.out.println(result);

	}

}
