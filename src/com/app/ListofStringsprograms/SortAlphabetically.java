package com.app.ListofStringsprograms;

import java.util.Arrays;
import java.util.List;

public class SortAlphabetically {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> list = Arrays.asList("Spring", "Java", "AWS");

		List<String> name = list.stream().sorted().toList();
		
		
		System.out.println(name);

	}

}
