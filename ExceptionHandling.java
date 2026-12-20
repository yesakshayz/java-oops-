



class ExceptionHandling {

    public static void main(String[] args) {
        
        int num1 = 10;
        int num2 = 0;

        try {

            int sum = num1/num2;
            System.out.println("sum = " + sum);
        }

        catch (Exception e) {

           // System.out.println("number can't be divide by zero");
           System.out.println(e.getMessage());

        }

        System.out.println("programe executed succesfully");

    }
}
