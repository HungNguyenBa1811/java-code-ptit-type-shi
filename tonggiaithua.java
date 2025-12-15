import java.util.Scanner;
public class tonggiaithua {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long mul = 1;
        long ans = 0;
        for(int i = 1; i <= n; i++){
            ans += mul;
            mul *= i + 1;
        }
        System.out.print(ans);
        sc.close();
    }
    // Biden
}