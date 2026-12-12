
import java.util.Scanner;

public class Assignment1 {

    static int sumRecursive(int n, int attendanceNo) {
        if (n == 0) {
            return 0;
        } else {
            int number;

            if (attendanceNo % 2 == 1) {
                number = 2 * n - 1;
            } else {
                number = 2 * n;
            }

            return number + sumRecursive(n - 1, attendanceNo);
        }
    }

    static int sumIterative(int n, int attendanceNo) {
        int total = 0;

        for (int i = 1; i <= n; i++) {
            if (attendanceNo % 2 == 1) {
                total += 2 * i - 1;
            } else {
                total += 2 * i;
            }
        }

        return total;
    }

    static void printSeries(int n, int attendanceNo) {
        for (int i = 1; i <= n; i++) {
            if (attendanceNo % 2 == 1) {
                System.out.print(2 * i - 1);
            } else {
                System.out.print(2 * i);
            }

            if (i < n) {
                System.out.print(" + ");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter attendance number: ");
        int attendanceNo = sc.nextInt();

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("N must not be negative.");
            return;
        }

        if (attendanceNo % 2 == 1) {
            System.out.println("\nOdd Attendance Number:");
        } else {
            System.out.println("\nEven Attendance Number:");
        }

        System.out.print("\nRecursive: ");
        printSeries(n, attendanceNo);
        System.out.println(" = " + sumRecursive(n, attendanceNo));

        System.out.print("\nIterative: ");
        printSeries(n, attendanceNo);
        System.out.println(" = " + sumIterative(n, attendanceNo));
    }
}
