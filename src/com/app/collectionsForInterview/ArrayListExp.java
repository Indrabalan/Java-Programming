package com.app.collectionsForInterview;

import java.util.ArrayList;
import java.util.List;

public class ArrayListExp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		List<Integer> marks = new ArrayList<>();
		
		
		marks.add(70);
		marks.add(80);
		marks.add(90);
		
		System.out.println(marks.get(1));
		
		marks.remove(1);
		
		System.out.println(marks);

	}

}
