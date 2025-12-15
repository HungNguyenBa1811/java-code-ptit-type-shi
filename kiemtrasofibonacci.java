import java.util.Scanner;
public class kiemtrasofibonacci {
    static long[] f = new long[93];
    public static void sievefibo(){
        f[0] = 0;
        f[1] = 1;
        for(int i = 2; i < 93; i++){
            f[i] = f[i - 1] + f[i - 2];
        }
    }
    public static String check(long x){
        for(int i = 0; i < 93; i++){
            if(x == f[i]) return "YES";
            else if(x < f[i]) return "NO";
        }
        return "NO";
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        sievefibo();
        while(T-- > 0){
            long a = sc.nextLong();
            System.out.println(check(a));
        }
        sc.close();
    }
    // Biden
}