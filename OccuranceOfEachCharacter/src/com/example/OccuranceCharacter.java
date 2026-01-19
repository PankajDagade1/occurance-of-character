package com.example;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class OccuranceCharacter {
	
	public static void main(String[] args) {
		
		String str = "Mississippi";
		
	   Map<String, Long> mapCount = Arrays.stream(str.split(""))
	          .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
	   
	   System.out.println(mapCount);
	}

}
