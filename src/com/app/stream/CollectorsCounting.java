package com.app.stream;

import java.util.*;
import java.util.stream.*;

public class CollectorsCounting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> skills = Arrays.asList("Java", "Spring Boot", "Java", "Kafka", "Docker", "Java");

		long count = skills.stream().collect(Collectors.counting());

		System.out.println(count);
	}

}
