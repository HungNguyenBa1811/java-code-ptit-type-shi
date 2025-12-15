import java.util.*;

public class sapxepdoichotructiep {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int tmp = 0, cnt = 0;
        boolean check;
        for (int i = 0; i < n; i++) {
            check = false;
            for(int j = i + 1; j < n; j++){
                if(a[i] > a[j]){
                    tmp = a[i];
                    a[i] = a[j];
                    a[j] = tmp;
                    check = true;
                }
            }
            if (check) {
                cnt++;
                System.out.print("Buoc " + cnt + ": ");
                for (int j = 0; j < n; j++) {
                    System.out.print(a[j] + " ");
                }
                System.out.println();
            }
        }
        sc.close();
    }
    // Biden
}
