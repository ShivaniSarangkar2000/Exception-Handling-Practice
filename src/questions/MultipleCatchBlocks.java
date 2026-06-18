package questions;
//Multiple exceptions should be handled as per the hierarchy means root at last
//also we can catch multiple exceptions in single catch blocks using | but both exceptions should be distant
//not subclass or superclass in same catch block.


import java.util.Scanner;

//take another example from chatgpt
//copypaste
public class MultipleCatchBlocks {
    public static void main(String[] args) {
        try {
            int[] arr = {10, 20, 30};

            int result = arr[5] / 0; // May throw ArrayIndexOutOfBoundsException
            // or ArithmeticException
        }
        catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception caught: " + e);
        }

        System.out.println("Program continues...");
        //Exception caught: java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 3
        //Program continues...

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter a number: ");
            int num = Integer.parseInt(sc.nextLine());

            int result = 100 / num;
            System.out.println("Result = " + result);
        }
        catch (ArithmeticException | NumberFormatException e) {
            System.out.println("Invalid input or division by zero!");
        }finally {
            sc.close();
        }
        //Enter a number: 23
        //Result = 4
    }
}
