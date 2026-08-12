import java.util.Scanner;
public class task7 {
    static void palindrome(){
        for (int i = 100; i <=999 ; i++) {
             int yuz = i/100;
             int  on = (i%100)/10;
             int bir = i%10;

              if (yuz == bir){
                  System.out.println(i);
              }
        }
    }

    static void main() {
        palindrome();
    }
}
