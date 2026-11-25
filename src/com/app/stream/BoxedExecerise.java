package com.app.stream;

import java.util.*;

import java.util.stream.*;

public class BoxedExecerise {

	public static void main(String args[]) {
		
		
		IntStream numbers = IntStream.rangeClosed(1, 5);
		System.out.println(numbers.boxed().collect(Collectors.toList()));
		
		
		

	}

}
