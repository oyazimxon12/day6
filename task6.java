import java.util.Scanner;
public class task6 {
    static void uchlik(){
        for (int i = 100; i <=999 ; i++) {
            int yuz = i / 100;
            int on = (i % 100) / 10;
            int bir = i % 10;

            if (yuz == 3 || bir == 3) {
                System.out.println(i);
            }
        }
    }

    static void main() {
        uchlik();
    }
}
