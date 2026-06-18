package basics;
//Exception : Is an event that disrupts the normal flow of the program.
//It is an object which is thrown at runtime.

public class Errors {
    public static void main(String[] args) {
        //1. Syntax Error - programmer's mistake
        //System.out.println("This code has missing semiclon")

        //2.Logical Error
        int [] numerators = {10,200,30,40};
        int [] denominators = {1,2,0,4};
        for(int i = 0; i < 10; i++){
            //i < 10
            //ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
            try {
                System.out.println(divide(numerators[i], denominators[i]));
            }catch (Exception e){
                System.out.println(e);
            }
        }
        System.out.println("Good Job!!");
    }
    //10
    //100
    //java.lang.ArithmeticException: / by zero
    //-1
    //10
    //java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
    //java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 4
    //java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 4
    //java.lang.ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 4
    //java.lang.ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 4
    //java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 4
    //Good Job!!
    public static int divide(int a, int b){
        //Handling the Exception
        try{
            return a/b;
        }
        catch (ArithmeticException e){//It is an object which is thrown at runtime.
            System.out.println(e);
            return -1;
        }



        //10
        //100
        //java.lang.ArithmeticException: / by zero
        //Infinity for float but for int -1
        //10
        //Good Job!!









    }
}
        //Logical error -- programmer's mistake
        // return a * b;
        //10
        //400
        //90
        //160
        //Good Job!!



        //Runtime Error  - Program will crash during runtime errors
        //Program will run except some cases
        //So we will handle those exceptions

        //return a/b;
        //10
        //100
        //--> ArithmeticException: / by zero
        //View - Appearance - Enter/Exit presentation mode


