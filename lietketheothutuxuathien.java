import java.util.*;
import java.io.*;

public class lietketheothutuxuathien {
    public static void main(String[] args) throws Exception {
        ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream("NHIPHAN.in")));
        @SuppressWarnings("unchecked")
        ArrayList<String> a = (ArrayList<String>) ois.readObject();
        Set<String> b = new TreeSet<>();
        for (String x : a) {
            String[] c = x.trim().toLowerCase().split("\\s+");
            b.addAll(Arrays.asList(c));
        }
        ois.close();
        Scanner sc = new Scanner(new File("VANBAN.in"));
        while (sc.hasNext()) {
            String x = sc.next().toLowerCase();
            if (b.contains(x)) {
                System.out.println(x);
                b.remove(x);
            }
        }
        sc.close();
    }
    // Biden
}
