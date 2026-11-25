package com.app.stream;

import java.util.*;
import java.util.stream.Collectors;

public class CollectorsPartitioningBy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> num = Arrays.asList(10, 15, 20, 25, 30, 35, 40, 45);
		
		
//	Map<Boolean,List<Integer>>	result = num.stream().collect(Collectors.partitioningBy(n->n%2==0));
//	
//	System.out.println(result);

		
		
//	Map<Boolean,Long> result = 	num.stream().collect(Collectors.partitioningBy(n->n%2 ==0,Collectors.counting()));
//	
//	System.out.println(result);
		
		
     Map<Boolean,IntSummaryStatistics> result = num.stream().collect(Collectors.partitioningBy(n->n%2==0,Collectors.summarizingInt(n->n)));	
	
     
     System.out.println(result);
		
	}

}
