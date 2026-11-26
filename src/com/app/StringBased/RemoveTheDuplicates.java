package com.app.StringBased;

import java.util.List;
import java.util.stream.Collectors;

public class RemoveTheDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String name  = "Programming";
		
		List<Character> list = name.chars().distinct().mapToObj(c->(char)c).collect(Collectors.toList());

		
		System.out.println(list);
		
		
		
	}

}
