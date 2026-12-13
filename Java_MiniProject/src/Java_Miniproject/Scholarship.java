import java.util.Scanner;

class Scholarship {

public static void main(String[] args){
Scanner sc = new Scanner(System.in);

System.out.println("Enter Your Marks:");
int marks = sc.nextInt();

System.out.println("Enter Your Income:");
int income = sc.nextInt();

	
	if(marks>=75)
	{
	if(income<=800000){
	System.out.print("eligible for scolarship ");
	} else{
	System.out.print("Your not eligible for scholarship : your income is too High ");
	}
	}else{
	System.out.print("Your not eligible for scholarship : your mark is too Low ");
	}

}
}