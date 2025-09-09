package com.lamdbaExample2;

public class LambdaEx2 {

	public static void main(String[] args) {
		MyFunction  myFunction = (t1,t2) -> System.out.println(t1 + " " + t2);
		
		myFunction.apply("Abbas", "Faleel");

	}

}
