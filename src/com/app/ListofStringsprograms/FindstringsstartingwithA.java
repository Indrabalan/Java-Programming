package com.app.ListofStringsprograms;

import java.util.Arrays;
import java.util.List;

public class FindstringsstartingwithA {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> list = Arrays.asList("Apple", "Banana", "Ant");
		
		
		List<String> startWithA = list.stream().filter(n->n.startsWith("A")).toList();
		
		System.out.println(startWithA);

	}

}
