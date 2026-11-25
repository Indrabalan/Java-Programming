	package com.app.streamhigh;
	
	import java.util.*;
	import java.util.stream.*;
	
	public class GroupBywithStream {
	
		public static void main(String[] args) {
			// TODO Auto-generated method stub
	
			List<String> names = Arrays.asList("Raj", "Ravi", "Kumar", "Kiran", "Priya");
	
			Map<Character, Optional<String>> result = names.stream().collect(
					Collectors.groupingBy(n -> n.charAt(0), Collectors.maxBy(Comparator.comparingInt(String::length))));
	
			System.out.println(result);
		}
	
	}
