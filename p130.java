import java.util.Scanner;
public class p130 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        long n = input.nextInt();
        long A;
        long p = 1;
        long s = 0;
        while (n > 0) {
            s = s + p * (n % 2);
            p = p * 10;
            n = n / 2;
        }
        System.out.print(s);
    }
}
