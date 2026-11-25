package com.app.stream;

import java.util.*;

public class PeekExercise1 {

	
	public static void main(String[] args) {
		
		List<Integer> numbers = Arrays.asList(5, 10, 15, 20, 25, 30);
		
		numbers.stream().peek(n->System.out.println("Before filter: "+n)).filter(n->n>15).peek(n->System.out.println("After filter: "+n))
		.forEach(n->System.out.println("Final: "+n));
		
	}
}
