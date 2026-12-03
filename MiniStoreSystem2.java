/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ministoresystem2;

/**
 *
 * @author acer
 */import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class MiniStoreSystem2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // -------------------------
        //  Ask store & cashier (once)
        // -------------------------
        System.out.print("Enter Store Name: ");
        String storeName = input.nextLine();

        System.out.print("Enter Cashier Name: ");
        String cashierName = input.nextLine();

        System.out.println("\n====================================");
        System.out.println("   WELCOME TO " + storeName.toUpperCase());
        System.out.println("   Cashier: " + cashierName);
        System.out.println("====================================");

        // Outer loop - serve multiple customers without restarting program
        char serveMore = 'Y';
        do {
            // Use ArrayLists to record multiple items in one receipt
            ArrayList<String> items = new ArrayList<>();
            ArrayList<Integer> qtys = new ArrayList<>();
            ArrayList<Double> subtotals = new ArrayList<>();

            double grossTotal = 0.0; // sum of item subtotals

            // -------------------------
            // Inner loop - add items
            // -------------------------
            while (true) {
                System.out.println("\nAvailable Products:");
                System.out.println("[1] Tissue   - PHP10");
                System.out.println("[2] C2       - PHP18");
                System.out.println("[3] Piattos  - PHP27");
                System.out.println("[4] Checkout / Proceed to Payment");
                System.out.print("Choose product (1-4): ");

                int choice;
                // validate numeric input
                if (!input.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number (1-4).");
                    input.nextLine(); // consume bad input
                    continue;
                }
                choice = input.nextInt();

                if (choice == 4) {
                    // go to checkout
                    input.nextLine(); // consume trailing newline
                    break;
                }

                String productName = "";
                double price = 0.0;

                if (choice == 1) {
                    productName = "Tissue";
                    price = 10.0;
                } else if (choice == 2) {
                    productName = "C2";
                    price = 18.0;
                } else if (choice == 3) {
                    productName = "Piattos";
                    price = 27.0;
                } else {
                    System.out.println("Invalid choice! Try again.");
                    continue;
                }

                System.out.print("Enter Quantity: ");
                int quantity;
                if (!input.hasNextInt()) {
                    System.out.println("Invalid quantity. Returning to menu.");
                    input.nextLine(); // consume bad input
                    continue;
                }
                quantity = input.nextInt();
                input.nextLine(); // consume newline after quantity

                // compute subtotal and add to lists
                double subtotal = price * quantity;
                grossTotal += subtotal;

                items.add(productName);
                qtys.add(quantity);
                subtotals.add(subtotal);

                System.out.println(quantity + " x " + productName + " = PHP" + String.format("%.2f", subtotal));
                System.out.println("Current total: PHP" + String.format("%.2f", grossTotal));
            } // end inner loop

            // If no items, skip checkout
            if (grossTotal == 0.0) {
                System.out.println("\nNo items were purchased. Transaction cancelled.");
            } else {
                // -------------------------
                // Customer Type (discount category)
                // Option A chosen earlier: user selects type
                // Student = 10%, Senior = 20%, Regular = 0%
                // -------------------------
                System.out.println("\nCustomer Type:");
                System.out.println("[1] Regular");
                System.out.println("[2] Student (10% off)");
                System.out.println("[3] Senior  (20% off)");
                System.out.print("Choose (1-3): ");

                int custType;
                if (!input.hasNextInt()) {
                    System.out.println("Invalid input. Defaulting to Regular.");
                    input.nextLine();
                    custType = 1;
                } else {
                    custType = input.nextInt();
                    input.nextLine(); // consume newline
                }

                double customerDiscountRate = 0.0;
                if (custType == 2) {
                    customerDiscountRate = 0.10; // 10%
                } else if (custType == 3) {
                    customerDiscountRate = 0.20; // 20%
                } // else regular remains 0%

                // -------------------------
                // Store discount (5% if gross total >= 200)
                // -------------------------
                double storeDiscountRate = (grossTotal >= 200.0) ? 0.05 : 0.0;

                // -------------------------
                // Highest discount wins (rule B)
                // -------------------------
                double appliedDiscountRate = Math.max(customerDiscountRate, storeDiscountRate);

                // compute totals after discount
                double discountAmount = grossTotal * appliedDiscountRate;
                double totalAfterDiscount = grossTotal - discountAmount;

                // -------------------------
                // VAT 12% applied AFTER discount (Option 2)
                // -------------------------
                double vat = totalAfterDiscount * 0.12;
                double finalAmount = totalAfterDiscount + vat;

                // -------------------------
                // Payment - require sufficient payment
                // -------------------------
                double payment;
                while (true) {
                    System.out.print("\nEnter Payment Amount (PHP): ");
                    if (!input.hasNextDouble()) {
                        System.out.println("Invalid amount. Please enter a number.");
                        input.nextLine();
                        continue;
                    }
                    payment = input.nextDouble();
                    input.nextLine(); // consume newline
                    if (payment < finalAmount) {
                        System.out.println("Insufficient payment. Final amount is PHP" + String.format("%.2f", finalAmount));
                    } else {
                        break;
                    }
                }
                double change = payment - finalAmount;

                // -------------------------
                // Date & Time for receipt
                // -------------------------
                LocalDateTime now = LocalDateTime.now();
                DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                String timestamp = now.format(fmt);

                // -------------------------
                // PRINT RECEIPT (table-like)
                // -------------------------
                System.out.println("\n=========================================");
                System.out.printf("            %s%n", storeName.toUpperCase());
                System.out.println("           OFFICIAL RECEIPT");
                System.out.println("=========================================");
                System.out.println("Date/Time: " + timestamp);
                System.out.println("Cashier: " + cashierName);
                System.out.println("-----------------------------------------");
                System.out.printf("%-5s %-12s %12s%n", "Qty", "Item", "Subtotal");
                System.out.println("-----------------------------------------");

                for (int i = 0; i < items.size(); i++) {
                    System.out.printf("%-5d %-12s %12s%n", qtys.get(i), items.get(i),
                                      "PHP" + String.format("%.2f", subtotals.get(i)));
                }

                System.out.println("-----------------------------------------");
                System.out.printf("%-18s : %10s%n", "Gross Total", "PHP" + String.format("%.2f", grossTotal));
                System.out.printf("%-18s : %10s%n", "Applied Discount",
                                  (appliedDiscountRate > 0 ? (int)(appliedDiscountRate * 100) + "%" : "0%"));
                System.out.printf("%-18s : %10s%n", "Discount Amount", "PHP" + String.format("%.2f", discountAmount));
                System.out.printf("%-18s : %10s%n", "Total After Discount", "PHP" + String.format("%.2f", totalAfterDiscount));
                System.out.printf("%-18s : %10s%n", "VAT (12%)", "PHP" + String.format("%.2f", vat));
                System.out.println("-----------------------------------------");
                System.out.printf("%-18s : %10s%n", "FINAL AMOUNT", "PHP" + String.format("%.2f", finalAmount));
                System.out.printf("%-18s : %10s%n", "Payment", "PHP" + String.format("%.2f", payment));
                System.out.printf("%-18s : %10s%n", "Change", "PHP" + String.format("%.2f", change));
                System.out.println("=========================================");
                System.out.println(" Thank you for shopping at " + storeName + "!");
                System.out.println("=========================================");
            } // end transaction

            // -------------------------
            // Ask to serve another customer (repeat)
            // -------------------------
            System.out.print("\nServe another customer? (Y/N): ");
            String ans = input.nextLine().trim();
            serveMore = (ans.length() > 0) ? ans.charAt(0) : 'N';

        } while (serveMore == 'Y' || serveMore == 'y');

        System.out.println("\nSystem shutting down. Goodbye!");
        input.close();
    }
}
     
