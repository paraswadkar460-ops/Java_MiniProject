import java.util.Scanner;

class GSTCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double price, rate, gstAmount, finalPrice;
        String product;

        System.out.print("Enter product name: ");
        product = sc.nextLine();

        System.out.print("Enter product price: ");
        price = sc.nextDouble();

        System.out.print("Enter GST rate: ");
        rate = sc.nextDouble();

        gstAmount = price * rate / 100;
        finalPrice = price + gstAmount;

        System.out.println("Product = " + product);
        System.out.println("Price = Rs. " + price);
        System.out.println("GST Amount = Rs. " + gstAmount);
        System.out.println("Final Price = Rs. " + finalPrice);

            }
}
