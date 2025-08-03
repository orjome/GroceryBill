package grocerybillcalculator;

import java.util.Scanner;

public class GroceryBillCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt for coupon
        System.out.print("Enter coupon amount as a decimal (example .10 for 10%): ");
        double coupon = scanner.nextDouble();

        // Validate coupon
        if (coupon <= 0 || coupon > 1) {
            coupon = 0.10;  // default to 10%
            System.out.println("Invalid coupon value. Coupon set to 10%.");
        }

        double[] bills = new double[4];
        double monthlyTotal = 0;

        // Prompt for 4 weeks of grocery bills
        for (int i = 0; i < 4; i++) {
            System.out.print("Enter grocery bill for week " + (i + 1) + ": ");
            bills[i] = scanner.nextDouble();
            monthlyTotal += bills[i];
        }

        // Calculate averages
        double weeklyAverage = monthlyTotal / 4;
        double monthlyTotalWithCoupon = monthlyTotal * (1 - coupon);
        double weeklyAverageWithCoupon = weeklyAverage * (1 - coupon);

        // Display results
        System.out.printf("\nMonthly Total (No Coupon): $%.2f\n", monthlyTotal);
        System.out.printf("Weekly Average (No Coupon): $%.2f\n", weeklyAverage);
        System.out.printf("Monthly Total (With Coupon): $%.2f\n", monthlyTotalWithCoupon);
        System.out.printf("Weekly Average (With Coupon): $%.2f\n", weeklyAverageWithCoupon);

        scanner.close();
    }
}
