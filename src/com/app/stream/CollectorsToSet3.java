package com.app.stream;

import java.util.*;
import java.util.stream.*;

public class CollectorsToSet3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> names = Arrays.asList("Indran", "Ramadoss", "KalaRani");

		String result = names.stream().collect(Collectors.joining(", ", "[", "]"));

		System.out.println(result);
		
		System.out.println("Indran");
		
		

	}

}
