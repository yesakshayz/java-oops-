



// Q4. Write a program in Java to find the sum of the first 100 natural numbers.



class naturalNumbers {

    public static void main(String[] args) {

        int sum = 1;

        for (int i = 0; i <= 100; i++) {

            sum = sum + i;

        }

        System.out.println("Sum = " + sum);

    }
}