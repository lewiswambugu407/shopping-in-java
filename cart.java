import java.util.Scanner;

public class ShoppingCart {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("What item would you like to buy?: ");
        String item = scanner.nextLine();

        System.out.print("What is the price for each?: ");
        double price = scanner.nextDouble();

        System.out.print("How many would you like?: ");
        int quantity = scanner.nextInt();

        double total = price * quantity;
        System.out.println("\nYou have bought " + quantity + " " + item + "(s)");
        System.out.printf("Your total is $%.2f\n", total);

        scanner.close();
    }
}