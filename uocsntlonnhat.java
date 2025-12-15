import java.util.Scanner;
public class uocsntlonnhat {
    public static int nt(long x){
        if(x < 2) return 0;
        for (int i = 2; i <= Math.sqrt(x); i++){
            if(x % i == 0) return 0;
        }
        return 1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            long n = sc.nextLong();
            long max = 0;
            for(long i = 1; i <= Math.sqrt(n); i++){
                if(n % i == 0){
                    long j = n / i;
                    if(nt(j) == 1 && j > max){
                        max = j;
                        break;
                    }
                    if(nt(i) == 1 && i > max){
                        max = i;
                    }
                }
            }
            System.out.println(max);
        }
        sc.close();
    }
    // Biden
}