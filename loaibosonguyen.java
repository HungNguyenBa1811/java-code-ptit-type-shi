import java.util.*;
import java.io.*;

public class loaibosonguyen {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("DATA.in"));
        sc.nextInt();
        ArrayList<String> a = new ArrayList<>();
        while (sc.hasNext()) {
            a.add(sc.next());
        }
        ArrayList<String> res = new ArrayList<>();
        for (String x : a) {
            try {
                int _ = Integer.valueOf(x);
            } catch (NumberFormatException _) {
                res.add(x);
            }
        }
        Collections.sort(res);
        for (String x : res)
            System.out.print(x + " ");
        sc.close();
    }
    // Biden
}
