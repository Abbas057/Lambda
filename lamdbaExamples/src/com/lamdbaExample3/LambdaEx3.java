package com.lamdbaExample3;

public class LambdaEx3 {

	public static void main(String[] args) {
		
		StateOwner stateowner = new StateOwner();
		stateowner.addListiner((oldState, newState) ->{
			System.out.println("Change is updated");
		});

	}

}
