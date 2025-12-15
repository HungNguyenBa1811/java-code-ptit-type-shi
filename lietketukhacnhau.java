import java.util.*;
import java.io.*;

public class lietketukhacnhau {
    public static void main(String[] args) throws IOException {
        File f = new File("VANBAN.in");
        Scanner sc = new Scanner(f);
        Map<String, Integer> mp = new TreeMap<>();
        while (sc.hasNext()) {
            String s = sc.next().toLowerCase();
            mp.put(s, mp.getOrDefault(s, 0) + 1);
        }
        for (Map.Entry<String, Integer> e : mp.entrySet()) {
            System.out.println(e.getKey());
        }
        sc.close();
    }
    // Biden
}