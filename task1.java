import java.util.Scanner;
public class task1 {
    static void tortkarrali(int a, int b){
        for (int i = a+1;  i<b; i++) {
            if (i % 4 ==0){
                System.out.println(i);
            }
        }
    }
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        tortkarrali(a, b);
    }
}