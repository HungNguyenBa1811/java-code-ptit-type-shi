import java.util.*;

public class sapxepchon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int cnt = 0;
        for (int i = 0; i < n - 1; i++) {
            cnt++;
            int jmin = i;
            for (int j = i + 1; j < n; j++) {
                if (a[j] < a[jmin])
                    jmin = j;
            }
            int tmp = a[jmin];
            a[jmin] = a[i];
            a[i] = tmp;
            System.out.print("Buoc " + cnt + ": ");
            for (int j = 0; j < n; j++)
                System.out.print(a[j] + " ");
            System.out.println();
        }
        sc.close();
    }
    // Biden
}
