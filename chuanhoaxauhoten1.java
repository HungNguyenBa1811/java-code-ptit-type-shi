import java.util.*;

public class chuanhoaxauhoten1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        sc.nextLine();
        while (T-- > 0) {
            String s = sc.nextLine();
            String[] w = s.toLowerCase().trim().split("\\s+");
            for(String x : w) {
                System.out.print(x.substring(0, 1).toUpperCase() + x.substring(1) + " ");
            }
            System.out.println();
        }
        sc.close();
    }
    // Biden
}