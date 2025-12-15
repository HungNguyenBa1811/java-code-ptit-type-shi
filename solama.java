import java.util.*;

public class solama {
    static Map<Character, Integer> roman = new HashMap<>();
    public static void main(String[] args) {
        roman.put('I', 1);
        roman.put('V', 5);
        roman.put('X', 10);
        roman.put('L', 50);
        roman.put('C', 100);
        roman.put('D', 500);
        roman.put('M', 1000);
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            String s = sc.next();
            int sum = 0;
            int tmp = roman.get(s.charAt(0));
            for (int i = 0; i < s.length(); i++) {
                if (roman.get(s.charAt(i)) <= tmp) {
                    sum += roman.get(s.charAt(i));
                    tmp= roman.get(s.charAt(i));
                } else {
                    if (s.charAt(i) == 'V' || s.charAt(i) == 'X') {
                        sum = sum - 2 + roman.get(s.charAt(i));
                    }
                    else if (s.charAt(i) == 'L' || s.charAt(i) == 'C') {
                        sum = sum - 20 + roman.get(s.charAt(i));
                    }
                    else if (s.charAt(i) == 'D' || s.charAt(i) == 'M') {
                        sum = sum - 200 + roman.get(s.charAt(i));
                        tmp = roman.get(s.charAt(i - 1));
                    }
                }
            }
            System.out.println(sum);
        }
        sc.close();
    }
    // Biden
}
