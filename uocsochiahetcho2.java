import java.util.Scanner;
public class uocsochiahetcho2 {
    public static void solve(long a){
        int cnt = 0;
        for(int i = 1; i <= (int) Math.sqrt(a); i++){
            if(a % i == 0){
                long j = a / i;
                if(i == j){
                    if(i % 2 == 0) cnt++;
                } else {
                    if(i % 2 == 0) cnt++;
                    if(j % 2 == 0) cnt++;                    
                }
            }
        }
        System.out.println(cnt);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            long a = sc.nextLong();
            solve(a);
        }
        sc.close();
    }
    // Biden
}