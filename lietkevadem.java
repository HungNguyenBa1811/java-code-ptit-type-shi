import java.util.*;

public class lietkevadem {
    static boolean check(String s) {
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i - 1) > s.charAt(i))
                return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Integer> mp = new LinkedHashMap<>();
        while (sc.hasNext()) {
            String s = sc.next();
            if (s.equals("-")) break;
            if (check(s)) {
                mp.put(s, mp.getOrDefault(s, 0) + 1);
            }
        }
        
        List<Map.Entry<String, Integer>> a = new ArrayList<>(mp.entrySet());
        Collections.sort(a, (e1, e2) -> e2.getValue().compareTo(e1.getValue()));

        for (Map.Entry<String, Integer> entry : a) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
        sc.close();
    }
    // Biden
}