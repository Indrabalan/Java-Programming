package com.app.ListofStringsprograms;

import java.util.Arrays;
import java.util.List;

public class FilterStringsByLength {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> list = Arrays.asList("Java", "Spring", "SQL", "Microservices", "AWS");

		List<String> listResult = list.stream().filter(n -> n.length() > 4).toList();
		
		System.out.println(listResult);

	}

}
