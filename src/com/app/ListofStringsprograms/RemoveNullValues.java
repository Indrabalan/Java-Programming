package com.app.ListofStringsprograms;

import java.util.Arrays;
import java.util.List;

public class RemoveNullValues {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> list = Arrays.asList("Java", null, "Spring");
		
		
		List<String> listResult = list.stream().filter(n->n!=null).toList();
		
		
		System.out.println(listResult);

	}

}
