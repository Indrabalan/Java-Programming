package com.app.streamhigh;

import java.util.*;
import java.util.stream.Collectors;

public class CollectorsToMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> words = Arrays.asList("apple", "ant", "bat", "ball", "apricot");

		Map<Character, List<String>> mapList = words.stream()
				.collect(Collectors.groupingBy(n -> n.charAt(0),Collectors.toList()));

		System.out.println(mapList);

	}

}
