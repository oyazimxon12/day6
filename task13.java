import java.util.Scanner;
public class task13 {
    static void root(int n){
        for (int i = 0; i <= n ; i++) {
            System.out.println(i + " - >" + Math.sqrt(i));
        }
    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        root(n);
    }
}
