import java.util.Scanner;
public class task15 {
    static void candyprice(int a){
        for (double i = 0.1 ; i <= 1; i+=0.1) {
            System.out.println(i + " kg = " + a * i );
        }
    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Konfet narxi : ");
        int a = sc.nextInt();
        candyprice(a);
    }
}
