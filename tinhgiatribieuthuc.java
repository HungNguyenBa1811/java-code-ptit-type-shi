import java.util.Scanner;
import java.util.Stack;
import java.io.File;
import java.io.IOException;

public class tinhgiatribieuthuc {
    public static int prior(char x) {
        switch (x) {
            case '^':
                return 3;
            case '*':
            case '/':
                return 2;
            case '+':
            case '-':
                return 1;
            default:
                return -1;
        }
    }

    public static long calc(long a, long b, char c) {
        switch (c) {
            case '+':
                return a + b;
            case '-':
                return a - b;
            case '*':
                return a * b;
            case '/':
                return a / b;
            default:
                return -1;
        }
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("BIEUTHUC.in"));
        int T = sc.nextInt();
        while (T-- > 0) {
            String s = sc.next();
            Stack<Character> st = new Stack<>();
            Stack<Long> val = new Stack<>();

            for (int i = 0; i < s.length(); i++) {
                char si = s.charAt(i);

                if (Character.isDigit(si)) {
                    long num = 0;
                    while (i < s.length() && Character.isDigit(s.charAt(i))) {
                        num = num * 10 + (s.charAt(i) - '0');
                        i++;
                    }
                    i--;
                    val.push(num);
                } else if (si == '(') {
                    st.push(si);
                } else if (si == ')') {
                    while (!st.isEmpty() && st.peek() != '(') {
                        long x1 = val.pop();
                        long x2 = val.pop();
                        val.push(calc(x2, x1, st.pop()));
                    }
                    st.pop();
                } else {
                    while (!st.isEmpty() && prior(st.peek()) >= prior(si)) {
                        long x1 = val.pop();
                        long x2 = val.pop();
                        val.push(calc(x2, x1, st.pop()));
                    }
                    st.push(si);
                }
            }

            while (!st.isEmpty()) {
                long x1 = val.pop();
                long x2 = val.pop();
                val.push(calc(x2, x1, st.pop()));
            }

            System.out.println(val.peek());
        }
        sc.close();
    }
    // Biden
}