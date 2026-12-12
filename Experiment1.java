
public class Experiment1 {

    static int factorialRecursive(int n) {
        if (n == 0) {
            return 1;
        } else {
            return n * factorialRecursive(n - 1);
        }
    }

    static int factorialIterative(int n) {
        int factor = 1;

        for (int i = n; i >= 1; i--) {
            factor = factor * i;
        }

        return factor;
    }

    public static void main(String[] args) {
        int[] numbers = {0, 1, 5};

        for (int n : numbers) {
            System.out.println("n = " + n);
            System.out.println("Recursive: " + factorialRecursive(n));
            System.out.println("Iterative: " + factorialIterative(n));
            System.out.println();
        }
    }
}
