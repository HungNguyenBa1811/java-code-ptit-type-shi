import java.util.Scanner;
public class tinhsofib {
    static long[] f = new long[93];
    public static void sievefibo(){
        f[0] = 0;
        f[1] = 1;
        for(int i = 2; i < 93; i++){
            f[i] = f[i - 1] + f[i - 2];
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        sievefibo();
        while(T-- > 0){
            int a = sc.nextInt();
            System.out.println(f[a]);
        }
        sc.close();
    }
    // Biden
}