import java.util.Scanner;
public class p122 {
    public static void main(String[]args){
        Scanner input= new Scanner(System.in);
        int[]A= new int[20];
        for(int i=0; i<20; i++) {
            System.out.print("عدد را وارد کنید" + (i + 1) + "عدد");
            A[i] = input.nextInt();
        }
        System.out.print("عدد از آخر به اول");
             for(int i=19; i>=0 ;i--) {
                 System.out.print(A[i] + "");
             }
        }
    }