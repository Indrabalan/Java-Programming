package com.app.arrayBased;

import java.util.Arrays;

public class FindPositiveNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] num = { -5, 10, -2, 20 };

		int[] postive = Arrays.stream(num).filter(n -> n > 0).toArray();
		
		
		System.out.println(Arrays.toString(postive));
		
		
		//Negative 
		
	    int[]	negative = Arrays.stream(num).filter(n->n<0).toArray();
	    
	    
	    System.out.println(Arrays.toString(negative));
	}

}
