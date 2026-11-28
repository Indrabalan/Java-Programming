package com.app.ListofStringsprograms;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupStringsByLength {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		  List<String> list = Arrays.asList("Java", "SQL", "AWS");
		  
		Map<Integer,List<String>> result =  list.stream().collect(Collectors.groupingBy(String::length,Collectors.toList()));
		
		System.out.println(result);
		       

	}

}
