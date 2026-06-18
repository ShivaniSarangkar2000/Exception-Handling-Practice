package checkedunchecked;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
//FileNotFoundException is part of IOException , IOException is subclass of Exception
public class Test {
    public static void main(String[] args) throws FileNotFoundException {
        method2();
        System.out.println("Hello");
    }

    public  static void method2() throws FileNotFoundException {
        method1();
    }

    public static void method1() throws FileNotFoundException {
        try{
            FileReader fr = new FileReader("file.txt");
        }catch (FileNotFoundException e){
            System.out.println("File Not Found");
            throw new FileNotFoundException("oooops");

        }//File Not Found
        //Hello
    }

}
//file.txt (The system cannot find the file specified)