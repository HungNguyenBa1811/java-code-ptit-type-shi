import java.util.Scanner;
public class giaiphuongtrinhbacnhat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b;
        a = sc.nextInt();
        b = sc.nextInt();
        if(a == 0){
            if(b == 0){
                System.out.println("VSN");
            } else {
                System.out.println("VN");
            }
        } else {
            double ans = -1.0 * b / a;
            System.out.printf("%.2f%n", ans);
        }
        sc.close();
    }
    // Biden
}