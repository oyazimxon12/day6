 import java.util.Scanner;
 public class task12{
        static void candyPrice(int price) {
            for (double kg = 1.1; kg <= 2.0; kg += 0.1) {
                System.out.println(kg + " kg = " + price * kg);
            }
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("1 kg konfet narxi: ");
            int price = sc.nextInt();

            candyPrice(price);
        }
    }
