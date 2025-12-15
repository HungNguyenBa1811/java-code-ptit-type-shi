import java.util.*;

public class sapxepchen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        b[0] = a[0];
        int cnt = 1;
        System.out.println("Buoc 0: " + b[0]);
        for (int i = 1; i < n; i++) {
            System.out.print("Buoc " + cnt + ": ");
            b[cnt++] = a[i];
            int key = a[i];
            int j = i - 1;
            while (j >= 0 && b[j] > key) {
                b[j + 1] = b[j];
                j--;
            }
            b[j + 1] = key;
            for (int k = 0; k < cnt; k++)
                System.out.print(b[k] + " ");
            System.out.println();
        }
        sc.close();
    }
    // Biden
}
