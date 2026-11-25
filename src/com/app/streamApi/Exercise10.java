package com.app.streamApi;

import java.util.*;

public class Exercise10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(50, 20, 30, 10, 40);
		
		
		 Optional<Integer> op =  numbers.stream().filter(num->num>25).findFirst();
		 
		 System.out.println(op.orElse(-1));

	}

}
