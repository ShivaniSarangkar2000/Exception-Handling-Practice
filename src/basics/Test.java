package basics;

import com.sun.source.tree.TryTree;

public class Test {
    public static void main(String[] args) {
        try {
            level1();
        } catch (Exception o) {
            //System.out.println(e);//java.lang.ArrayIndexOutOfBoundsException:
            // Index 5 out of bounds for length 5

            //StackTraceElement[] stackTrace = o.getStackTrace();
            //for(int i=0; i<stackTrace.length; i++){
               // System.out.println(stackTrace[i]);
                //basics.Test.level3(Test.java:24)
                //basics.Test.level2(Test.java:28)
                //basics.Test.level1(Test.java:32)
                //basics.Test.main(Test.java:8)


            o.printStackTrace();
            //java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
            //	at basics.Test.level3(Test.java:31)
            //	at basics.Test.level2(Test.java:35)
            //	at basics.Test.level1(Test.java:39)
            //	at basics.Test.main(Test.java:8)


            }


        }


    public static void level3(){
        int [] array = new int[5]; //0 to 4
        array[5] = 10;//Index 5 out of bounds for length 5
    }

    public static void level2(){
        level3();

    }
    public static void level1(){
        level2();

    }
}


//StackTrace - provides detailed information
//Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
//	at basics.Test.level3(Test.java:10)
//	at basics.Test.level2(Test.java:14)
//	at basics.Test.level1(Test.java:18)
//	at basics.Test.main(Test.java:5)