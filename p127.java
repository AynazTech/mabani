import java.util.Scanner;
public class p127 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("تعداد اعداد");
        int n = input.nextInt();
        int[] A = new int[n];
        System.out.print("اعداد را وارد کنید");
        for (int i = 0; i < n; i++) {
            A[i] = input.nextInt();

        }
        System.out.print("اعداد از آخر به اول");
        for (int i = n - 1; i >= 0; i--) {
            System.out.print(A[i] + "");
        }
    }
}