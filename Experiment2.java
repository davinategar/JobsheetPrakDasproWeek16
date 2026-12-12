
import java.util.Scanner;

public class Experiment2 {

    static int calculatePower(int x, int y) {
        if (y == 0) {
            return 1;
        } else {
            return x * calculatePower(x, y - 1);
        }
    }

    static int calculatePowerIterative(int x, int y) {
        int result = 1;

        for (int i = 1; i <= y; i++) {
            result = result * x;
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number to calculate: ");
        int number = sc.nextInt();

        System.out.print("Exponent: ");
        int exponent = sc.nextInt();

        System.out.println("\n--- Power Calculation ---");
        System.out.println("Recursive: " + calculatePower(number, exponent));
        System.out.println("Iterative: " + calculatePowerIterative(number, exponent));
    }
}
