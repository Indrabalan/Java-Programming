package com.app.streamhigh;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupingwithSummarizingInt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> names = Arrays.asList("Raj", "Kumar", "Priya", "Ram");
		//IntSummaryStatistics summarizingInt
		
	  Map<Character,IntSummaryStatistics> result	= names.stream()
			  .collect(Collectors.groupingBy(n->n.charAt(0),Collectors.summarizingInt(String::length)));
	  
	  System.out.println(result);

	}

}
