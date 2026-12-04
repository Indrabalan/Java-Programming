package com.app.Calibo;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class FindTheDuplicateCharAndCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String name = "name of the name ";

		Arrays.stream(name.split("\\s")).collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet()
				.stream().filter(n -> n.getValue() > 1).forEach(n -> {
					System.out.println(n.getKey() + " : " + n.getValue());
				});

		List<Entry<String, Long>> listA = Arrays.stream(name.split("\\s"))
				.collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet().stream()
				.filter(n -> n.getValue() > 1).toList();

		System.out.println(listA);

		Map<String, Long> mapResult = Arrays.stream(name.split("\\s"))
				.collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet().stream()
				.filter(n -> n.getValue() > 1).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

		System.out.println(mapResult);
		
		//Find character count
		
		
		String text  = "Python and Java";
		
		
	   Map<Character,Long> mapDup = 	text.chars().mapToObj(c -> (char) c).filter(n->!n.isWhitespace(n)).collect(Collectors.groupingBy(n->n,Collectors.counting()))
		.entrySet().stream().filter(n ->n.getValue()>1).collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue));
	   
	   System.out.println(mapDup);
	   
	   
	   //find First repeated and non-repeated char 
	   
	   
	   
	   String name1 = "Indrabalan";
	   
	   
	  Character firstUnique =   name1.chars().mapToObj(c->(char) c).collect(Collectors.groupingBy(n->n,LinkedHashMap::new ,Collectors.counting()))
	                      .entrySet().stream().filter(f->f.getValue()==1).map(Map.Entry::getKey).findFirst().orElse(null);
	  
	  
	  System.out.println(firstUnique);
	  
	  
	  
	   
	  Character firstRepeated =   name1.chars().mapToObj(c->(char) c).collect(Collectors.groupingBy(n->n,LinkedHashMap::new ,Collectors.counting()))
	                      .entrySet().stream().filter(f->f.getValue()> 1).map(Map.Entry::getKey).findFirst().orElse(null);
	  
	  
	  System.out.println(firstRepeated);
	  
	  

	   
		             
		
		
		
		
		
		

	}

}
