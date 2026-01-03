import java.util.Scanner;
public class p126 {
    public static void main(String[]args){
        Scanner input= new Scanner(System.in);
        int[]A=new int[4];
        int s=0;
        int Avg=0;
        for(int i=0; i<4;i++) {
            System.out.print("عدد را وارد کنید" + (i + 1) + "عدد");
            A[i] = input.nextInt();
            s = s + A[i];
        }
        Avg= (int) (s*1.0/4);
        for(int i=0; i<4;i++) {
            int x = A[i];
            int a = 1;
            int b = 1;
            while (a <= x) {
                if (a == x && x > Avg) {
                    System.out.print(x+"");
                    break;
                }
               int temp=a+b;
                a = b;
                b = temp;
            }
        }
    }
}
