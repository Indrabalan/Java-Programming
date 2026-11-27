package com.app.StringBased;

import java.util.Arrays;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReverseEachWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		  String text = "Java Spring";
		  
		String reve =  IntStream.range(0, text.length()).mapToObj(n->text.charAt(text.length()-1-n))
				.map(String::valueOf).collect(Collectors.joining());
		
		System.out.println(reve);

		
		String result = Arrays.stream(text.split("\\s+"))
		        .map(w -> IntStream.range(0, w.length())
		                .mapToObj(n -> String.valueOf(w.charAt(w.length() - 1 - n)))
		                .collect(Collectors.joining()))
		        .collect(Collectors.joining(" "));
		
		System.out.println(result);
		
	}

}
