import java.util.*;

public class bosungdayso {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] dem = new int[201];
        int jmax = 0;
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            dem[x] = 1;
            jmax = Math.max(jmax, x);
        }
        boolean check = false;
        for (int i = 1; i < jmax; i++) {
            if (dem[i] == 0) {
                check = true;
                System.out.println(i);
                dem[i] = 1;
            }
        }
        if(!check) System.out.println("Excellent!");
        sc.close();
    }
    // Biden
}
