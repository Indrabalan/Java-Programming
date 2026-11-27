package com.app.StringBased;

import java.util.Map;
import java.util.stream.Collectors;

public class FirstRepeatedCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String name = "swiss";
		
		name.chars().mapToObj(c->(char) c).collect(Collectors.groupingBy(n->n,Collectors.counting())).entrySet().stream()
		                                  .filter(n->n.getValue()>1).map(Map.Entry::getKey).findFirst().ifPresent(System.out::println);
		
		
		
	Character chr =	name.chars().mapToObj(c->(char) c).collect(Collectors.groupingBy(n->n,Collectors.counting())).entrySet().stream()
        .filter(n->n.getValue()>1).map(Map.Entry::getKey).findFirst().orElse(null);
	
	System.out.println(chr);
 
	}

}
