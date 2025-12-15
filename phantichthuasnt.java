import java.util.Scanner;
public class phantichthuasnt {
    public static void solve(int x){
        for(int i = 2; i <= Math.sqrt(x); i++){
            int cnt = 0;
            while(x % i == 0){
                cnt++;
                x /= i;
            }
            if(cnt > 0) System.out.print(i + "(" + cnt + ") ");
        }
        if(x > 1) System.out.print(x + "(1)");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        int d = 1;
        while(T-- > 0){
            int a = sc.nextInt();
            System.out.print("Test " + d + ": ");
            d++;
            solve(a);
            System.out.println();
        }
        sc.close();
    }
    // Biden
}