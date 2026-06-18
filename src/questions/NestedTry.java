package questions;

import java.util.Scanner;

public class NestedTry {
    public static void main(String[] args) {
        int x,z;
        Scanner in = new Scanner(System.in);
        System.out.println("Enter number: ");
        x = in.nextInt();
        try {
            z = 82/x;
            System.out.println("Division: " + z);

            try {
                int a = 100 / (x-1);
                short arr[] = {15};
                arr[10] = 25;
                System.out.println("Inner Try end...");

            }catch (ArrayIndexOutOfBoundsException e) {//1
                System.out.println("Array indexing wrong");
            }
            System.out.println("Outer Try end...");
        }catch (ArithmeticException e){//2
            System.out.println("Division by zero");
        }
        System.out.println("Program end...");
    }
}

//Enter number:
//0
//Division by zero
//Program end...


//Enter number:
//82
//Division: 1
//Array indexing wrong
//Outer Try end...
//Program end...