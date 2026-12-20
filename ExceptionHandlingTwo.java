
class ExceptionHandlingTwo {

    public static void main(String[] args) {
        
        int num1 = 10;
        int num2 = 0;

        
        System.out.println("programe executation starts here");
        
        try {
            
            int sum = num1/num2;
            System.out.println("sum = " + sum);
        }

        finally {

            System.out.println("final block");

        }


        System.out.println("programe executed succesfully");

    }
}
