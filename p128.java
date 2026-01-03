import java.util.Scanner;
public class p128 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("تعداد اعداد");
        int n = input.nextInt();
        int[] A = new int[n];
        System.out.print("اعداد را وارد کن");
        for (int i = 0; i < n; i++) {
            A[i] = input.nextInt();
        }
        System.out.print("عدد مورد نظر برای شمارش تکرار ");
        int m = input.nextInt();
        int c = 0;
        for (int i = 0; i < n; i++) {
            if (A[i] == m) {
                c++;
            }
        }
        System.out.print(c);
    }
}