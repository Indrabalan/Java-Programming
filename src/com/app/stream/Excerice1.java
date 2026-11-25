package com.app.stream;

import java.util.*;
import java.util.stream.*;
public class Excerice1 {
	
	
	public static void main(String arg[]) {
		
		
		OptionalDouble result =	IntStream.range(1, 10).filter(n->n>100).average();
		
		result.ifPresent(avg->System.out.println(avg));
	}

}
