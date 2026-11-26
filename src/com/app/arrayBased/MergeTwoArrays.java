package com.app.arrayBased;

import java.util.Arrays;
import java.util.stream.IntStream;

public class MergeTwoArrays {
	
   public static void main(String[] args) {
	   int[] a = {1, 2, 3};
       int[] b = {4, 5, 6};
       
       
      int [] merged = IntStream.concat(Arrays.stream(a), Arrays.stream(b)).toArray();
      
      System.out.println(Arrays.toString(merged));
}

}
