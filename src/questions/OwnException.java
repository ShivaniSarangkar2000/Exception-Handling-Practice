package questions;
//custom exception
//Go to Run → Edit Configurations.
//Select your OwnException configuration.
//In Program arguments, enter values such as:
//10 5

class NegativeOutputException extends Exception{
    private int det;

    public NegativeOutputException(int a) {
        det = a;
    }

    @Override
    public String toString() {
        return "NegativeOutputException{" +
                "det=" + det +
                '}';
    }
}


public class OwnException {
    public static void main(String[] args) {

        int x = Integer.parseInt(args[0]);
        int y = Integer.parseInt(args[1]);
        int z;
        try{
            z = x * y;
            if (z < 0)
                throw new NegativeOutputException(z);
            System.out.println("Output: " + z);
    }catch (NegativeOutputException e){
            System.out.println("Caught: " + e);
        }
        System.out.println("Hi");
}
}
//Output: 50
//Hi