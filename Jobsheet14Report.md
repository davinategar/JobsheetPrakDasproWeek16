# JOBSHEET 14: Recursive Functions

Name: Davina Tegar Putri Ervia

NIM: 264107020083

GitHub: https://github.com/davinategar

## 1. Objectives

- Students are able to understand the concept of recursive functions.
- Students are able to implement recursive functions in program code.

## 2. Practical Work

### 2.1 Experiment 1: Factorial Function Using Recursion and Iteration

**The code:**

```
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
        System.out.println("Recursive: " + factorialRecursive(5));
        System.out.println("Iterative: " + factorialIterative(5));
    }
}
```

**The Result:**

![result-experiment1-1-jobsheet14](result-experiment1-1-jobsheet14.png)

**Questions:**

1. What is a recursive function? Point out the Base Case and the Recursion Call in the factorialRecursive() function, and explain the purpose of each.

   **Answer:**
   A recursive function is a function that calls itself to solve a problem step by step.

   - Base Case: ```if (n == 0)```. It stops the recursion and returns 1.
   - Recursion Call: ```factorialRecursive(n - 1)```. It calls the same function with a smaller number until it reaches the base case.

2. Run the program with n = 0, 1, and 5. Compare the results of factorialRecursive() and factorialIterative(). Explain the difference in the execution flow of the two functions.

   **Answer:**

   | Input (n) | Recursive | Iterative |
   |:---:|:---:|:---:|
   | 0 | 1 | 1 |
   | 1 | 1 | 1 |
   | 5 | 120 | 120 |

   Both functions produce the same results. However, the recursive function calls itself until it reaches the base case, while the iterative function uses a for loop to calculate the factorial.

3. Without running the program, write out the trace of the expansion phase and the substitution phase for the call factorialRecursive(4).

    **Answer:**

    Expansion Phase:

    factorialRecursive(4)
    = 4 * factorialRecursive(3)
    = 4 * 3 * factorialRecursive(2)
    = 4 * 3 * 2 * factorialRecursive(1)
    = 4 * 3 * 2 * 1 * factorialRecursive(0)

   Substitution Phase:

   = 4 * 3 * 2 * 1 * 1
   = 4 * 3 * 2 * 1
   = 4 * 3 * 2
   = 4 * 6
   = 24

   The final result is 24.

4. Change the Recursion Call from factorialRecursive(n-1) to factorialRecursive(n+1), then run the program with n = 5. Explain why a StackOverflowError occurs, and fix the program code.

   **Answer:**

    A StackOverflowError occurs because the function keeps calling itself with a bigger number. It never reaches the base case (n == 0), so the recursive calls continue until the call stack is full.

    The correct code is:

    ```
    static int factorialRecursive(int n) {
    if (n == 0) {
        return 1;
    } else {
        return n * factorialRecursive(n - 1);
      }
    }
    ```

    The function uses n - 1 to move closer to the base case.

### 2.2 Experiment 2 – Power Function Using Recursion

**The code:**

```
import java.util.Scanner;

public class Experiment2 {

    static int calculatePower(int x, int y) {
        if (y == 0) {
            return 1;
        } else {
            return x * calculatePower(x, y - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number;
        int exponent;

        System.out.print("Number to calculate: ");
        number = sc.nextInt();

        System.out.print("Exponent: ");
        exponent = sc.nextInt();

        System.out.println("Result: " + calculatePower(number, exponent));
    }
}
```

**The result:**

![result-experiment2-1-jobsheet14](result-experiment2-1-jobsheet14.png)

1. In Experiment 2, explain when the recursive calls of the calculatePower() function stop. Point out the Base Case and the Recursion Call in this function.

   **Answer:**
   The recursive calls stop when the exponent becomes 0.

  - Base Case: if (y == 0). It returns 1 and stops the recursion.
  - Recursion Call: calculatePower(x, y - 1). It calls the function again with a smaller exponent.

2. Predict the results of the calls calculatePower(5,0) and calculatePower(0,5), then run the program to check your answers. Explain the results.

   **Answer:**

   | Function Call | Result | Explanation |
   |---|---:|---|
   | `calculatePower(5,0)` | 1 | Any non-zero number raised to the power of 0 is 1. |
   | `calculatePower(0,5)` | 0 | Zero multiplied by itself gives 0. |

   Both results are correct because they follow the base case and recursive calculation.

3. Add program code to print the power calculation series. Example: calculatePower(2,5) prints 2x2x2x2x2x1 = 32.

   **Answer:**

   The code:

   ```
   import java.util.Scanner;

    public class Experiment2 {

    static int calculatePowerSeries(int x, int y) {
        if (y == 0) {
            System.out.print("1");
            return 1;
        } else {
            System.out.print(x + "x");
            return x * calculatePowerSeries(x, y - 1);
        }
    }


    public static void main(String[] args) {

        System.out.print("Calculation: ");
        int result = calculatePowerSeries(2, 5);
        System.out.println(" = " + result);
      }
    
    }
   ```

   The result:

   ![result-experiment2-2-jobsheet14](result-experiment2-2-jobsheet14.png)

4. Create a function calculatePowerIterative() for comparison. Test both functions using the same input and compare the results.

   **Answer:**

   The code:

   ```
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
   ```

   The result:

   ![result-experiment2-3-jobsheet14](result-experiment2-3-jobsheet14.png)

   Both functions produce the same result. The recursive function calls itself repeatedly until the exponent becomes 0, while the iterative function uses a for loop to multiply the number repeatedly.

### 2.3 Experiment 3 – Investment Balance Calculation Using Recursion

**The code:**

```
import java.util.Scanner;

public class Experiment3 {

    static double calculateProfit(double balance, int years) {
        if (years == 0) {
            return balance;
        } else {
            return 1.11 * calculateProfit(balance, years - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double initialBalance;
        int years;

        System.out.print("Initial balance amount: ");
        initialBalance = sc.nextDouble();

        System.out.print("Investment duration (years): ");
        years = sc.nextInt();

        System.out.print("Balance after " + years + " years: ");
        System.out.printf("%.2f%n", calculateProfit(initialBalance, years));
    }
}
```

**The Result:**

![result-experiment3-1-jobsheet14](result-experiment3-1-jobsheet14.png)

**Questions:**

1. In Experiment 3, point out the Base Case and the Recursion Call in the calculateProfit() function, and explain the purpose of each.

   **Answer:**

   - Base Case: if (years == 0). It returns the current balance when there are no more years to calculate.
   - Recursion Call: calculateProfit(balance, years - 1). It calculates the investment balance for the previous year and applies the 11% profit.

2. Write out the trace of the expansion phase and the substitution phase for the call calculateProfit(100000,3), then run the program to check the result.

   **Answer:**

   Expansion Phase:
    
   ```
   calculateProfit(100000, 3)
    = 1.11 * calculateProfit(100000, 2)
    = 1.11 * 1.11 * calculateProfit(100000, 1)
    = 1.11 * 1.11 * 1.11 * calculateProfit(100000, 0)
   ```

   Substitution Phase:

   ```
   = 1.11 * 1.11 * 1.11 * 100000
    = 1.11 * 1.11 * 111000
    = 1.11 * 123210
    = 136763.1
   ```

   The final balance is Rp136,763.10.

3. Predict the results of the calls calculateProfit(100000,0) and calculateProfit(100000,1), then verify them by running the program.

   **Answer:**

   | Function Call | Result | Explanation |
   |---|---:|---|
   | `calculateProfit(100000, 0)` | 100000.0 | No investment year has passed, so the balance stays the same. |
   | `calculateProfit(100000, 1)` | 111000.0 | The balance increases by 11% after one year. |

4. Modify the calculateProfit() function so that the profit percentage becomes an additional parameter. Test the program with an initial balance of Rp100,000, profit percentages of 5% and 10%, and an investment duration of 3 years. Compare the results.


   **Answer:**

   the code:

   ``` 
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
   ```

   the result:

   ![result-experiment3-2-jobsheet14](result-experiment3-2-jobsheet14.png)

   The 10% profit rate gives a higher final balance than the 5% rate because the investment earns more profit each year.

## 3. Assignment

### Assignment 1 – Sum of the First N Odd or Even Numbers

Create a Java program that uses two methods to calculate the sum of the first N numbers.

- Odd attendance number: Calculate the sum of the first N odd numbers.
- Even attendance number: Calculate the sum of the first N even numbers.
  
The program must use:
1. A recursive function.
2. An iterative function.
   
Both results must be compared.

**The code:**

```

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
```

**the result**

![result-Assignment-1-jobsheet14](result-Assignment-1-jobsheet14.png)

For comparison, if the attendance number is even:

![result-Assignment-1-2-jobsheet14](result-Assignment-1-2-jobsheet14.png)

The recursive function calculates the sum by calling itself with a smaller value of N until it reaches 0. The iterative function uses a for loop to add the numbers one by one. Both functions produce the same result, but they use different calculation methods.

### Assignment 2 – Tiered Discount Using Recursion

A store gives a 10% discount at each stage. The discount is calculated from the price after the previous discount.

The program must:
- Input the initial item price.
- Input the number of discount stages.
- Use a recursive function to calculate the discount.
- Display the price after each discount stage.
- Display the final price.

**the code**

```

import java.util.Scanner;

public class Assignment2 {

    static double calculateDiscount(double price, int stages, int currentStage) {
        if (stages == 0) {
            return price;
        } else {
            double newPrice = price * 0.90;

            System.out.printf(
                "Price after discount stage %d: Rp%.2f%n",
                currentStage, newPrice
            );

            return calculateDiscount(newPrice, stages - 1, currentStage + 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the initial price: ");
        double initialPrice = sc.nextDouble();

        System.out.print("Enter the number of discount stages: ");
        int stages = sc.nextInt();

        if (initialPrice < 0 || stages < 0) {
            System.out.println("Invalid input.");
            return;
        }

        System.out.println();

        double finalPrice = calculateDiscount(initialPrice, stages, 1);

        System.out.printf("%nFinal price: Rp%.2f%n", finalPrice);
    }
}
```

**the result**

![result-Assignment-2-jobsheet14](result-Assignment-2-jobsheet14.png)

The recursive function calculates a 10% discount by multiplying the current price by 0.90.

After each discount, the function calls itself again with:
- The new item price.
- One less discount stage.
- The next stage number.

The recursion stops when the number of discount stages becomes 0. At that point, the function returns the final price.
