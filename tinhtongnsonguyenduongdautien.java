import java.util.Scanner;
public class tinhtongnsonguyenduongdautien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            long a = sc.nextLong();
            System.out.println(a * (a + 1) / 2);
        }
        sc.close();
    }
    // Biden
}
