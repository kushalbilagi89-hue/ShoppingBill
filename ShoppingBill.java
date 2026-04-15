import java.util.Scanner;

public class ShoppingBill {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("------ Shopping Bill Generator ------");

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();
        sc.nextLine(); // clear buffer

        String[] items = new String[n];
        double[] prices = new double[n];
        double total = 0;

        // Input items
        for (int i = 0; i < n; i++) {
            System.out.println("\nItem " + (i + 1));

            System.out.print("Enter item name: ");
            items[i] = sc.nextLine();

            System.out.print("Enter price: ");
            prices[i] = sc.nextDouble();
            sc.nextLine(); // clear buffer

            total += prices[i];
        }

        // Output Bill
        System.out.println("\n=========== BILL ===========");

        for (int i = 0; i < n; i++) {
            System.out.printf("%-10s : ₹%.2f\n", items[i], prices[i]);
        }

        System.out.println("-----------------------------");
        System.out.printf("Total Amount : ₹%.2f\n", total);

        // Optional Discount
        if (total > 1000) {
            double discount = total * 0.10;
            double finalAmount = total - discount;

            System.out.printf("Discount (10%%) : ₹%.2f\n", discount);
            System.out.printf("Final Amount   : ₹%.2f\n", finalAmount);
        }

        System.out.println("Thank You for Shopping!");

        sc.close();
    }
}
