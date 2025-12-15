import java.util.*;

public class xauconlonnhat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String res = new String();
        int i = 0;
        while (i < s.length()){
            char c = s.charAt(i);
            int k = i;
            for (int j = i + 1; j < s.length(); j++) {
                if (c < s.charAt(j)){
                    c = s.charAt(j);
                    k = j;
                }
            }
            for(int j = i; j < s.length(); j++)
                if (c == s.charAt(j)){
                    res += c;
                    k = j;
                }
            i = k + 1;
        }
        System.out.println(res);
        sc.close();
    }
    // Biden
}
