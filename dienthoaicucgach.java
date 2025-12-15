import java.util.*;

public class dienthoaicucgach {
    public static String check (StringBuilder s) {
        for (int i = 0; i < s.length() / 2; i++) {
            if (s.charAt(i) != s.charAt(s.length() - 1 - i))
                return "NO";
        }
        return "YES";
    }
    public static void main(String[] args) {
        Map<Character, Character> mp = new HashMap<>();
        String[] builder = {
            "ABC", 
            "DEF", 
            "GHI", 
            "JKL", 
            "MNO", 
            "PQRS", 
            "TUV", 
            "WXYZ"
        };
        char digit = '2';
        for (String x : builder) {
            for (char c : x.toCharArray()) {
                mp.put(c, digit);
            }
            digit++;
        }
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            String s = sc.next().toUpperCase();
            StringBuilder ans = new StringBuilder();
            for (int i = 0; i < s.length(); i++) {
                ans.append(mp.get(s.charAt(i)));
            }
            System.out.println(check(ans));
        }
        sc.close();
    }
    // Biden
}
