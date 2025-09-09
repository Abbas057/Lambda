package com.lamdbaExample1;

import java.util.Comparator;

public class LambdaEx1 {

	public static void main(String[] args) {
		
		// Anonymous inner class
		Comparator<String> stringComparator = new Comparator<String>() {
			
			@Override
			public int compare(String o1, String o2) {
				
				return o1.compareTo(o2);
			}
		};
		
		int comparison = stringComparator.compare("Abbas", "Devilliers");
		System.out.println(comparison);
		
		// Lambda expression
		
		Comparator<String> stringComporatorLambda = (o1,o2) -> o1.compareTo(o2);
		
		int comparisonLambda = stringComporatorLambda.compare("Abbas", "Devillers");
		System.out.println(comparison);
		

	}

}
