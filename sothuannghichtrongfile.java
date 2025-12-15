import java.io.*;
import java.util.*;

public class sothuannghichtrongfile {
    public static boolean check(int x) {
        if (x < 10) return false;
        String s = String.format("%d", x);
        if (s.length() % 2 == 0) return false;
        for (int i = 0; i <= s.length() / 2; i++)
            if (s.charAt(i) != s.charAt(s.length() - 1 - i) || (s.charAt(i) - '0') % 2 == 0)
                return false;
        return true;
    }
    public static void main(String[] args) throws Exception {
        final int MAX = 1000000;
        int[] dem = new int[MAX + 1];
        int[] demex = new int[MAX + 1];
        ObjectInputStream ois1 = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA1.in")));
        ObjectInputStream ois2 = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA2.in")));
        @SuppressWarnings("unchecked")
        ArrayList<Integer> a = (ArrayList<Integer>) ois1.readObject();
        @SuppressWarnings("unchecked")
        ArrayList<Integer> b = (ArrayList<Integer>) ois2.readObject();
        for (int x : a) {
            if (check(x)) {
                dem[x]++;
            }
        }
        for (int x : b) {
            if (check(x)) {
                demex[x]++;
            }
        }
        int cnt = 0;
        for (int i = 2; i <= MAX; i++){
            if (dem[i] > 0 && demex[i] > 0){
                System.out.println(i + " " + (dem[i] + demex[i]));
                cnt++;
            }
            if (cnt == 10) break;
        }

        ois1.close();
        ois2.close();
    }
    // Biden
}
 