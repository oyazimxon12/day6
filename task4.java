import java.util.Scanner;
public class task4 {
    static void sakkiz(){
        for (int i = 10;  i<=99; i++) {

            int onlik = i / 10;
            int birlik = i % 10;
            if (onlik == 8 || birlik == 8) {
                System.out.println(i);
            }
        }
    }

    static void main() {
        sakkiz();
    }
}
