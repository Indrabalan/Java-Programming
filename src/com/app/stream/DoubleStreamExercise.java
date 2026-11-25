package com.app.stream;

import java.util.*;
import java.util.stream.*;

public class DoubleStreamExercise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
	
		double[] num = {10.5, 20.5, 30.5, 40.5, 50.5};
		
		 DoubleSummaryStatistics result1 =   DoubleStream.of(num).filter(n->n < 30.0).summaryStatistics();
		 
		 System.out.println(result1.getSum());
		 
		 System.out.println(result1.getAverage());
		 
		 
		 double[] numbers = {10.0, 20.0, 30.0, 40.0};
		 
		 
		double result2 =  DoubleStream.of(numbers).map(n->n*2).sum();
		
		System.out.println(result2);
		
		
		double[] numbers1 = {10.0, 15.0, 20.0, 25.0, 30.0};
		
		
		double result3 = DoubleStream.of(numbers1).filter(n->n>15.0).map(n->n*2).sum();
		
		System.out.println(result3);
		
		
		double[] num1 = {10.5, 20.5, 30.5};
		
		DoubleStream result4 = DoubleStream.of(num1);
		
		System.out.println(result4.boxed().collect(Collectors.toList()));
		
		
	    List<String> numbers5 = Arrays.asList("10.5", "20.5", "30.5", "40.5");
	    
	    
	    double result5 = numbers5.stream().mapToDouble(Double::parseDouble).sum();
	    
	    System.out.println(result5);
	    
	    
	    List<String> numbers6 = Arrays.asList("100","200","300","400");
	    
	   long result6 =  numbers6.stream().mapToLong(Long::parseLong).sum();
	   
	   System.out.println(result6);
	   
	   List<String> numbers7 = Arrays.asList("10","20","30","40");
	   
	  double result7 =  numbers7.stream().mapToInt(Integer::parseInt).average().orElse(0.0);
	  
	  System.out.println(result7);
	     
	    
	    
	    
	    
	    
	}
	
	
	

}
