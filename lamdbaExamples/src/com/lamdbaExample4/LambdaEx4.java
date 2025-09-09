package com.lamdbaExample4;


import java.io.FileOutputStream;
import java.io.IOException;

public class LambdaEx4 {

	public static void main(String[] args) throws IOException {
		
		MyInterface myInterface = text -> System.out.println(text);
		
		myInterface.printIt("Hey There!");
		
		myInterface.printUtf8To("Hello There!", new FileOutputStream("application.properties"));
		
		MyInterface.printItToSystemOut("Static method");

	}

}
