import java.util.Scanner;
public class task10 {
    static void counting(){
        int count = 0;
        for (int i = 100; i <= 999; i++) {
           if (i % 3 == 0 && i % 5 == 0){
               count++;

           }
        }
        System.out.println(count);
    }

    static void main() {
        counting();
    }
}
