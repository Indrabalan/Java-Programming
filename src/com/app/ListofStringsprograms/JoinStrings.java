package com.app.ListofStringsprograms;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class JoinStrings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		   List<String> list = Arrays.asList("Java", "Spring", "AWS");
		   
		   
		String result =   list.stream().collect(Collectors.joining(","));
		
		System.out.println(result);

	}

}
