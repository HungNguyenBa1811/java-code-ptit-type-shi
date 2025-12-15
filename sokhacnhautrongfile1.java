import java.util.*;
import java.io.*;

public class sokhacnhautrongfile1 {
    public static void main(String[] args) throws IOException {
        File f = new File("DATA.in");
        Scanner sc = new Scanner(f);
        Map<Integer, Integer> mp = new TreeMap<>();
        while (sc.hasNextInt()) {
            int n = sc.nextInt();
            mp.put(n, mp.getOrDefault(n, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> e : mp.entrySet()) {
            System.out.println(e.getKey() + " " + e.getValue());
        }
        sc.close();
    }
    // Biden    
}
