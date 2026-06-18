package questions;

public class Throws1 {
    public static void main(String[] args) {
        int a = 5;
        int b = 10;

        try {
           int  res = compute(a,b);
            System.out.println("a = "+ a);
            System.out.println("b = "+ b);
            System.out.println("res = "+ res);
        } catch (ArithmeticException e) {
            System.out.println("Division by zero");
        }
        System.out.println("hello");


    }
    static int compute(int a, int b) throws ArithmeticException{
        return (a/(b-10));//Division by zero
        //hello


    }

}
