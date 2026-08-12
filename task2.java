import java.util.Scanner;
public class task2 {
    static void kopaytma() {
        Scanner sc = new Scanner(System.in);
        int kopaytma = 1;
        int son;

        do {
            son = sc.nextInt();
            if (son != 0) {
                kopaytma *= son;
            }
        }
            while (son != 0) ;
                System.out.println(kopaytma);
    }
    public static void main(String[] args){
           kopaytma();
    }
}

