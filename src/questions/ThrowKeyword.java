package questions;

import java.util.Scanner;

public class ThrowKeyword {
    static void checkAge(int age){
        if (age < 18){
            throw new ArithmeticException("No Covid Vaccine - You must be at least 18 years old");
        }else {
            System.out.println("Covid Vaccine Granted!");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age: ");
        int age = sc.nextInt();
        checkAge(age);
    }
}
//11
//Exception in thread "main" java.lang.ArithmeticException: No Covid Vaccine - You must be at least 18 years old
//	at questions.ThrowKeyword.checkAge(ThrowKeyword.java:8)
//	at questions.ThrowKeyword.main(ThrowKeyword.java:17)


//18
//Covid Vaccine Granted!