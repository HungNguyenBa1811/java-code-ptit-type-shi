import java.util.*;
import java.io.*;

public class thongketukhacnhautrongfilenhiphan {
    public static void main(String[] args) throws Exception {
        ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA.in")));
        @SuppressWarnings("unchecked")
        ArrayList<String> a = (ArrayList<String>) ois.readObject();
        Map<String, Integer> mp = new HashMap<>();
        for (String s : a) {
            String[] w = s.trim().toLowerCase().split("[^a-z0-9]+");
            for(int i = 0; i < w.length; i++) {
                if (!w[i].isEmpty()) {
                    mp.put(w[i], mp.getOrDefault(w[i], 0) + 1);
                }
            }
        }
        mp.entrySet().stream()
            .sorted(
                Map.Entry
                    .<String, Integer>comparingByValue(Comparator.reverseOrder())
                    .thenComparing(Map.Entry.comparingByKey())
            )
            .forEach(e -> System.out.println(e.getKey() + ' ' + e.getValue()));
        ois.close();
    }
    // Biden
}
