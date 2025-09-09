package com.lamdbaExample5;

public class LambdaEx5 {
	
	static String staticVariable = "whatsuppp!";
	
	private String instanceVariable = "blablabla";

	public void doIt() {

		String localVariable = "Hello ";

		MyInterface2 myInterface2 = (text) -> {
			System.out.println(localVariable + " "+ text + " "+ staticVariable + " "+ instanceVariable);
		};
		
		myInterface2.printit("There");
		
		instanceVariable = "sdfsdf";
		
		System.out.println(instanceVariable);
	
	}

	public static void main(String[] args) {
		
		LambdaEx5 obj = new LambdaEx5();
		obj.doIt();

	}

}
