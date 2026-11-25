package com.app.stream;


import java.util.*;
public class BoxedExercise1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> numbers = Arrays.asList(10, 20, 30, 40);
		
		System.out.println("Sum using mapToInt : "+numbers.stream().mapToInt(n->n).sum());
		
		System.out.println("Sum using reduce : "+ numbers.stream().reduce(0, (a,b)-> a+ b));

	}

}
