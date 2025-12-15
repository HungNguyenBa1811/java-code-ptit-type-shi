import java.util.*;

public class matrannhiphan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int cnt = 0;
        for (int i = 0; i < n; i++) {
            int no1 = 0;
            for (int j = 0; j < 3; j++) {
                int x = sc.nextInt();
                if (x == 1) {
                    no1++;
                }
            }
            if (no1 == 2 || no1 == 3)
                cnt++;
        }
        System.out.print(cnt);
        sc.close();
    }
    // Biden
}