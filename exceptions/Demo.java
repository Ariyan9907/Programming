package com.src.exceptions;
import java.util.*;

class InputException extends Exception{
	@Override
	public String getMessage() {
		// TODO Auto-generated method stub
		return "Input Mismatched";
	}
}

class ATM{
	int pin=1234;
	
	void verify(int enteredPin) throws InputException {
		if(enteredPin==pin) {
			System.out.println("Your balance is 10000");
		}
		else {
			throw new InputException();
		}
	}
	
}

public class Demo {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		ATM atm = new ATM();
		int enteredPin;
		    try {
		    	System.out.println("Enter Pin:");
		    	enteredPin=sc.nextInt();
		    	atm.verify(enteredPin);
		    	
		    }
		    catch(InputException e1){
		    	
		    	try {
		    		System.out.println("Enter again:");
			    	enteredPin=sc.nextInt();
					atm.verify(enteredPin);
				} catch (InputException e2) {
					System.out.println(e2.getMessage());
					try {
			    		System.out.println("Enter again:");
				    	enteredPin=sc.nextInt();
						atm.verify(enteredPin);
					} catch (InputException e3) {
						System.out.println("Contact Bank");
					}
				}
		    	
		    }
		}


}
