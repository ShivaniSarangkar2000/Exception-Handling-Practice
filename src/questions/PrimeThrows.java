package questions;

import java.io.IOException;
import java.util.Scanner;

public class PrimeThrows {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        int i = 0;
        int n = 0;
        System.out.println("Enter the limit :");
        int lim = scanner.nextInt();
        System.out.println("Prime numbers from 1 to limit are");
        for(i = 1; i <= lim; i++ ){
          int count = 0;
          for(n = i; n>= 1; n--){
              if(i % n == 0){
                  count = count + 1;
              }
          }if(count ==2){
                System.out.println(" " + i);
            }
        }
    }
}
//Enter the limit :
//15
//Prime numbers from 1 to limit are
// 2
// 3
// 5
// 7
// 11
// 13