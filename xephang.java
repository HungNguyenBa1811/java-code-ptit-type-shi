import java.util.*;

public class xephang {
    public static int max(int a, int b) {
        return (a > b) ? a : b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] t = new int[105];
        int[] d = new int[105];
    
        for(int i = 0; i < n; i++){
            t[i] = sc.nextInt();
            d[i] = sc.nextInt();
        }
        for(int i = 0; i < n - 1; i++){
            for(int j = 0; j < n - i - 1 ; j++){
                if(t[j] > t[j + 1]){
                    int temp = t[j + 1];
                    t[j + 1] = t[j];
                    t[j] = temp;
                    temp = d[j + 1];
                    d[j + 1] = d[j];
                    d[j] = temp;
                }
            }
        }
        int ans = t[0] + d[0];
        for (int i = 1; i < n; i++){
            ans = max(ans, t[i]) + d[i];
        }
        System.out.print(ans);
        sc.close();
    }
    // Biden
}
