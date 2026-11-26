package com.app.StringBased;

import java.util.Arrays;
import java.util.List;

public class CheckPalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 String str = "madam";
		 
		 
		 boolean isPalindrome = new StringBuilder(str).reverse().toString().equalsIgnoreCase(str);
		 
		 System.out.println(isPalindrome);
		 
		 
		 List<String> list = Arrays.asList("madam", "hello", "level", "java", "racecar");
		 
		 
		 
		 


	}

}
