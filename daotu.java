import java.util.*;

public class daotu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        sc.nextLine();
        while (T-- > 0) {
            String s = sc.nextLine();
            String[] w = s.split("\\s+");
            for (String x : w) {
                System.out.print((new StringBuilder(x)).reverse() + " ");
            }
            System.out.println();
        }
        sc.close();
    }
    // Biden
}
