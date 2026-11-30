package Program;

import java.util.Scanner;

public class RupeeToDollerCalculator {
	
	public static void main(String[] args) {
					
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Ruppes");
		
		int rupees=sc.nextInt();
		
		double ruppescurrentRate=95.62 ;
		double rupeesInDoller =rupees/ruppescurrentRate;
		
		
		System.out.println("How many doller will get "+rupeesInDoller);
	}

}