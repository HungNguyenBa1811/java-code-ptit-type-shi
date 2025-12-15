import java.util.*;

public class soxacach {
    static int[] X = new int[20];
    static int[] visited = new int[20];
    static int n;

    public static void ktao(){
        for(int i = 1; i <= n; i++) {
            visited[i] = 0;
            X[i] = i;
        }
    }

    public static void in() {
        if (check()) {
            for (int i = 1; i <= n; i++) {
                System.out.print(X[i]);
            }
            System.out.println();
        }
    }

    public static void Try(int i) {
        for (int j = 1; j <= n; j++) {
            if (visited[j] == 0) {
                X[i] = j;
                visited[j] = 1;
                if (i == n)
                    in();
                else
                    Try(i + 1);
                visited[j] = 0;
            }
        }
    }

    public static boolean check() {
        for(int i = 1; i < n; i++) {
            if(Math.abs(X[i] - X[i + 1]) == 1) 
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            ktao();
            n = sc.nextInt();
            Try(1);
        }
        sc.close();
    }
    // Biden    
}
