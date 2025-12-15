import java.util.*;

public class xulyvanban {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = new String();
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            s += line;
        }
        String[] sentence = s.split("[.!?]");
        for (String x : sentence) {
            String[] w = x.toLowerCase().trim().split("\\s+");
            System.out.print(w[0].toUpperCase().charAt(0) + w[0].substring(1) + " ");
            for (int j = 1; j < w.length; j++) {
                System.out.print(w[j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
    // Biden
}
