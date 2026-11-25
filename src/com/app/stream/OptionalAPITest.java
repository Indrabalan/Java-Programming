package com.app.stream;

import java.time.LocalDate;
import java.util.Optional;

public class OptionalAPITest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String name = null;

		if (name != null) {
			System.out.println(name.toUpperCase());
		}

		Optional<String> name1 = Optional.ofNullable(null);

		name1.ifPresent(System.out::println);

		Optional<String> result = Optional.of("Indran");

		result.ifPresent(System.out::println);

		Optional<String> result1 = Optional.ofNullable(null);

		System.out.println(result1.isPresent());

		Optional<String> result2 = Optional.ofNullable(null);

		System.out.println(result2.orElse("Default Name"));

		Optional<String> result3 = Optional.ofNullable(null);

		System.out.println(result3.orElseGet(() -> "Java Developer"));

		Optional<String> upper = result.map(String::toUpperCase);
		System.out.println(upper.get());

		LocalDate date = LocalDate.now();
		System.out.println(date);
		
		
		

	}

}
