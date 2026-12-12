
import java.util.Scanner;

public class Experiment3 {

    static double calculateProfit(double balance, int years, double rate) {
        if (years == 0) {
            return balance;
        } else {
            return (1 + rate / 100) *
                   calculateProfit(balance, years - 1, rate);
        }
    }

    public static void main(String[] args) {
        double initialBalance = 100000;
        int years = 3;

        double result5 = calculateProfit(initialBalance, years, 5);
        double result10 = calculateProfit(initialBalance, years, 10);

        System.out.println("Balance with 5% profit: Rp" + result5);
        System.out.println("Balance with 10% profit: Rp" + result10);
    }
}
