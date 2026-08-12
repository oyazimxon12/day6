import java.util.Scanner;
public class task3 {
    static void numbers(int a, int b){
        int count = 0;
        for (int i = a; i <= b ; i++) {
            System.out.println(i);
            count ++;
        }
        System.out.println("Sonlar soni : " + count);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        numbers(a, b);
    }
}
