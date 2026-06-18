package questions;

public class Throw1 {
    public static void main(String[] args) {
        int x = 10, y = 20;
        int z;
        z = x + y;
        try{
            throw new ArithmeticException();
        }catch (Exception e){
            System.out.println("Exception caught");
            System.out.println("Addition: " + z);
        }
    }
}
//Exception caught --->explicitly throwing exception
//Addition: 30