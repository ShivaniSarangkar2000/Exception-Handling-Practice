package questions;

public class TryCatch {
    public static void main(String[] args) {
        int a [] = new int[2];
        try {
            System.out.println("Access element three: " + a[3]);
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Exception thrown: " + e);
        }
        System.out.println("Out of the block");
//Index 3 out of bounds for length 2
//Out of the block

        try{
            int data = 100/0;
            System.out.println(data);

        }catch (ArithmeticException e){
            System.out.println(e);//java.lang.ArithmeticException: / by zero
        }
    }
}
