import java.util.Scanner;
public class chiatamgiac {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            int n, h;
            n = sc.nextInt();
            h = sc.nextInt();
            for(int idx = 1; idx < n; idx++){
                double x = Math.sqrt(1.0 * idx / n);
                System.out.printf("%.6f ", x * h);
            }
            System.out.println();
        }
        sc.close();
    }
    // Biden
}