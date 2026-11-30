import java.util.Scanner;

class StudentMarkCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int sub1, sub2, sub3, sub4, sub5;
        int total;
        double percentage;

        System.out.print("Enter marks of Subject 1: ");
        sub1 = sc.nextInt();

        System.out.print("Enter marks of Subject 2: ");
        sub2 = sc.nextInt();

        System.out.print("Enter marks of Subject 3: ");
        sub3 = sc.nextInt();

        System.out.print("Enter marks of Subject 4: ");
        sub4 = sc.nextInt();

        System.out.print("Enter marks of Subject 5: ");
        sub5 = sc.nextInt();

        total = sub1 + sub2 + sub3 + sub4 + sub5;

        percentage = (total / 500.0) * 100;

        System.out.println("Total Marks = " + total);
        System.out.println("Percentage = " + percentage + "%");

        sc.close();
    }
}