import java.util.Scanner;

class  IncomeTaxCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

	System.out.println("Enter Your Income:");
        int Income = sc.nextInt();
  
	if(Income<=250000){

		System.out.println("No Tax Will Apply");

	}else if(Income>250000 && Income<=500000){

		System.out.println("5% Tax Will Apply");

	}else if(Income>500000 && Income<=750000){

		System.out.println("10% Tax Will Apply");

	}else if(Income>750000 && Income<=1000000){

		System.out.println("15% Tax Will Apply");

	}else if(Income>1000000 && Income<=1250000){

		System.out.println("20% Tax Will Apply");

	}else if(Income>1250000 && Income<=1500000){

		System.out.println("25% Tax Will Apply");

	}else {

		System.out.println("30% Tax Will Apply");
	}





	

    }
}
