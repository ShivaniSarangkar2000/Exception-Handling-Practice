package checkedunchecked;

public class FinallyKeyword {
    public static void main(String[] args) {

        //System.out.println(divide(1,0));

        try {
            System.out.println("Inside try block");
            int result = 10/0;
        }catch (ArithmeticException e){
            System.out.println("Inside catch block");
        }finally {
            System.out.println("Inside finally block");
        }
        //Inside try block
        //Inside catch block
        //Inside finally block


    }
    public static int divide ( int a, int b){
        //Handling the Exception
        try {
            return a / b;
        } catch (ArithmeticException e) {//It is an object which is thrown at runtime.
            System.out.println(e);
            return -1;

            //java.lang.ArithmeticException: / by zero
            //-1
        }finally {
            System.out.println("Bye");
            //java.lang.ArithmeticException: / by zero
            //Bye
            //-1
        }
    }

}

