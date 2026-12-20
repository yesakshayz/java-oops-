
/* 
Question: Division Calculator

Write a Java program that takes two numbers as input from the user and divides the first number by the second.

Requirements:
1. Handle ArithmeticException when the user enters 0 as the divisor.
2. Handle InputMismatchException when the user enters something other than a number.
3. Use try, catch, and finally.
4. Display "Program execution completed" inside the finally block.

Expected output:
Enter first number: 10
Enter second number: 0

Error: Cannot divide by zero.
Program execution completed.
 */

import java.util.InputMismatchException;
import java.util.Scanner;

class ProExeptionHandling {

    public static void main(String[] args) {

        int num1;
        int num2;
        int result;

        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("enter first number: ");
            num1 = sc.nextInt();

            System.out.print("enter second number: ");
            num2 = sc.nextInt();

            result = num1 / num2;
            System.out.println("result = " + result);

        }

        catch (ArithmeticException e) {

            System.out.println("Error: cannot divide by zero.");

        }

        catch (InputMismatchException e) {

            System.out.println(e.getMessage());

        }

        finally {

            System.out.println("program execution completed.");

        }

        sc.close();
    }

}
