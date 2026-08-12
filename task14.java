import java.util.Scanner;
public class task14 {
    static void multiplication(int a, int b){
      int kopaytma = 1;
        for (int i = a; i <= b ; i++) {
            kopaytma *=i;
        }
        System.out.println(kopaytma);
    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        multiplication(a, b);
    }
}
