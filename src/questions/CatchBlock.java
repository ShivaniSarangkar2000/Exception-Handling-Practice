package questions;

public class CatchBlock {
    public static void main(String[] args) {


        int a[] = new int[2];
        try {
            System.out.println("Access element three: " + a[3]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception thrown: " + e);
        }
        System.out.println("Out of the block");
    }
}
//Exception thrown: java.lang.ArrayIndexOutOfBoundsException:
// Index 3 out of bounds for length 2
//Out of the block