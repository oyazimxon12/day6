import java.util.Scanner;
public class task9 {
    static void twenty(){

        for (int i = 100; i <=999 ; i++) {
             int yuz = i/100;
             int  on = (i%100)/10;
             int bir = i%10;

             if (yuz + on + bir == 20){
                 System.out.println(i);
             }
        }
    }

    static void main() {
        twenty();
    }
}
