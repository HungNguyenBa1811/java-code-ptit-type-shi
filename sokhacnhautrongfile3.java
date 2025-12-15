import java.util.*;
import java.io.*;

public class sokhacnhautrongfile3 {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream sc = new ObjectInputStream(new FileInputStream("DATA.in"));
        @SuppressWarnings("unchecked")
        ArrayList<Integer> a = (ArrayList<Integer>) sc.readObject();
        int[] mp = new int[a.size()];
        for (int x : a) {
            mp[x]++;
        }
        for (int i = 0; i < 1000; i++) {
            if (mp[i] > 0) {
                System.out.println(i + " " + mp[i]);
            }
        }
        sc.close();
    }
    // Biden
}
