import java.util.Scanner;
public class p1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("تعداد اعداد را وارد کنید");
        int n = input.nextInt();
        int[] A = new int[n];
        System.out.print("اعداد را وارد کنید");
        for (int i = 0; i < n; i++) {
            A[i] = input.nextInt();
        }
        System.out.print("عدد مورد نظر برای پیدا کردن اندیس را وارد کنید");
        int m = input.nextInt();
        int R = -1;
        for (int i = 0; i < n; i++) {
            if (m == A[i]) {
                R = i;
                break;
            }
        }
        System.out.print(R);
    }
}
