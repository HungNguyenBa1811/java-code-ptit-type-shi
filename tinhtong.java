import java.util.*;
import java.io.*;

public class tinhtong {
    public static boolean check(String s) {
        if (s.length() > 11) return false;
        long x = 0;
        long max = (long) Integer.MAX_VALUE;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) < '0' || s.charAt(i) > '9')
                return false;
            x = x * 10 + (s.charAt(i) - '0');
        }
        if (x > max) return false;
        return true;
    }
    public static void main(String[] args) throws IOException {
        File f = new File("DATA.in");
        Scanner sc = new Scanner(f);
        long ans = 0;
        while (sc.hasNext()) {
            String s = sc.next();
            try {
                ans += Integer.parseInt(s);
            } catch (NumberFormatException ex) {
            }
        }
        System.out.println(ans);
        sc.close();
    }
    // Biden
}
