import java.util.Scanner;
public class task8 {
    static void qoshish(){

        for (int i = 10; i <=99 ; i++) {

            int on = i / 10;
            int bir = i % 10;


            if (on + bir == 9  || on + bir == 15){
                System.out.println(i);
            }
        }
    }

    static void main() {
        qoshish();
    }
}
