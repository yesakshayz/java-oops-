



// Write a program in Java to find the quotient and remainder of two given numbers.


class QuotientAndRemainder {

    public static void main(String[] args) {

        int a = 20;
        int b = 3;

        int quotient;
        int remainder;

        quotient = a / b;
        remainder = a % b;

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println(quotient);
        System.out.println(remainder);

    }

}



/* 
import java.util.Scanner;

class QuotientAndRemainder {

    public static void main(String[] args) {

        int a;
        int b;
        int quotient;
        int remainder;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the 1st number");
        a = sc.nextInt();

        System.out.println("Enter the 1st number");
        b = sc.nextInt();

        System.out.println("QuotientAndRemainer");
        System.out.println("1st number = " + a);
        System.out.println("2nd number = " + b);
        System.out.println("Quotient = " + a / b);
        System.out.println("Remainder = " + a % b);

        sc.close();
    }

}

 */
