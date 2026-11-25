package com.app.predicate;



import java.util.function.*;
public class PredicateTest1 {
	
	
	public static void main (String arg[]) {
		
		
		Predicate<Integer> isAdult = age -> age >=21;
		Predicate<Integer> isBelowRetirementAge = age -> age <= 60;
		Predicate<Integer> isEligible = age -> age >=21 && age <=60;
		
		System.out.println(isAdult.test(18));
		System.out.println(isEligible.test(21));
		System.out.println(isEligible.test(35));
		System.out.println(isEligible.test(60));
		System.out.println(isBelowRetirementAge.test(65));
		
	}

}
