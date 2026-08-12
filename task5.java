import java.util.Scanner;
public class task5 {
    static void yettilik(){

        for (int i = 100; i <=999 ; i++) {
            int yuzlik = i/100;
            int onlik = (i%100)/10;
            int birlik = i % 10;

            if (onlik == 7){
                System.out.println(i);
            }
        }
    }
    public static void main(String[] args){
        yettilik();
    }
}
