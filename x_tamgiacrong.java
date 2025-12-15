import java.util.*;

public class x_tamgiacrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n - 1; i++) {
            for (int j = n - 1 - i; j > 0; j--) {
                System.out.print(" ");
            }
            for (int k = 0; k < 2 * i + 1; k++) {
                System.out.print((k == 0 || k == 2 * i) ? "*" : " ");
            }
            System.out.println();
        }
        for (int k = 0; k < 2 * (n - 1) + 1; k++) {
            System.out.print("*");
        }
        sc.close();
    }
    // Biden
}
