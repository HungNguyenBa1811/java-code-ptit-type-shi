import java.util.*;

public class chuanhoaxauhoten2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        sc.nextLine();
        while (T-- > 0) {
            String s = sc.nextLine();
            String[] w = s.toLowerCase().trim().split("\\s+");
            for (int i = 1; i < w.length; i++) {
                System.out.print(w[i].substring(0, 1).toUpperCase() + w[i].substring(1) + ((i == w.length - 1) ? "" : " "));
            }
            System.out.println(", " + w[0].toUpperCase());
        }
        sc.close();
    }
    // Biden
}