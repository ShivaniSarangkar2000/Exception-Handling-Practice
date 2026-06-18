package questions;

public class DemoFinally {
    public static void main(String[] args) {
        try {
            int  [] myarr = {11,22,33,55};
            System.out.println(myarr[10]);
        }catch (Exception e){
            System.out.println("Error: " + e);
        }finally {
            System.out.println("Finally block");
        }
    }

}//Error: java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 4
//Finally block
