package questions;

import java.util.Scanner;
//Multiple exceptions should be handled as per the hierarchy means root at last
//also we can catch multiple exceptions in single catch blocks using | but both exceptions should be distant
//not subclass or superclass in same catch block.

public class MultipleCatch {
    public static void main(String[] args) {
        int x, z;
        Scanner in = new Scanner(System.in);
        x = in.nextInt();

        try {
            z = 50 / x;
            System.out.println("Division : " + z);
            short arr[] = {5, 7, 8};
            arr[10] = 120;
            System.out.println("Try end...");
        } catch (ArithmeticException e) {
            System.out.println("Division by zero");
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Array index out");
        }
        System.out.println("Program end...");
    }
}
//5
//Division : 10
//Array index out
//Program end...

//0
//Division by zero
//Program end...
