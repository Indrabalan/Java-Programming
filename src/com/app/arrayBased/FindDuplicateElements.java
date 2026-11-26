package com.app.arrayBased;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FindDuplicateElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] num = {1, 2, 3, 2, 4, 1};
		
		
		Arrays.stream(num).boxed().collect(Collectors.groupingBy(n->n,Collectors.counting())).entrySet()
		                               .stream().filter(n->n.getValue()>1).forEach(n->{
		                            	   System.out.println(n.getKey()+" = "+n.getValue());
		                               });
		
		Arrays.stream(num).boxed().collect(Collectors.groupingBy(n->n,Collectors.counting())).entrySet()
        .stream().filter(n->n.getValue()>1).forEach(n->{
     	   System.out.println(n.getKey());
        });
		
		
		List<Integer> list =	Arrays.stream(num).boxed().collect(Collectors.groupingBy(n->n,Collectors.counting())).entrySet()
        .stream().filter(n->n.getValue()>1).map(Map.Entry::getKey).toList();
		
		System.out.println(list);
	}

}
