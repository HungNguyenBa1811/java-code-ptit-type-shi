import java.util.*;

public class kiemtradayngoacdung {
    static char dict(char x) {
        switch (x) {
            case ')':
                return '(';
            case ']':
                return '[';
            case '}':
                return '{';
            default:
                return '0';
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            String s = sc.next();
            Stack<Character> st = new Stack<>();
            for(int i = 0; i < s.length(); i++){
                if(st.empty()) st.push(s.charAt(i));
                else {
                    if(st.peek() == dict(s.charAt(i))) st.pop();
                    else st.push(s.charAt(i));
                }
            }
            System.out.println((st.empty()) ? "YES" : "NO");
        }
        sc.close();
    }
    // Biden
}
