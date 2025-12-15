import java.util.Scanner;
public class snt {
    public static int nt(long x){
        if(x == 2 || x == 3) return 1;
        if(x % 2 == 0 || x % 3 == 0 || x < 2) return 0;
        for(long  i = 5; i * i < x; i += 6){
            if(x % i == 0 || x % (i + 2) == 0)
                return 0;
        }
        return 1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            long a = sc.nextInt();
            if(nt(a) == 1){
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
        sc.close();
    }
    // Biden
}