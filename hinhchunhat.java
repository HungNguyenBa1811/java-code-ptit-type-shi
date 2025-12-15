import java.util.Scanner;
public class hinhchunhat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b;
        a = sc.nextInt();
        b = sc.nextInt();
        if(a > 0 && b > 0)
            System.out.print((a + b) * 2 + " " + a * b);
        else
            System.out.print(0);
        sc.close();
    }
    // Biden
}
