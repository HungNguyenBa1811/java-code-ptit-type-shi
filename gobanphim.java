import java.util.*;
import java.util.stream.Collectors;

public class gobanphim {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        List<Character> ft = new ArrayList<>();
        Stack<Character> bk = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '>') {
                if (!bk.empty()) {
                    ft.add(bk.peek());
                    bk.pop();
                }
            } else if (s.charAt(i) == '<') {
                if (!ft.isEmpty()) {
                    bk.push(ft.get(ft.size() - 1));
                    ft.remove(ft.size() - 1);
                }
            } else if (s.charAt(i) == '-') {
                if (!ft.isEmpty()) {
                    ft.remove(ft.size() - 1);
                }
            } else {
                ft.add(s.charAt(i));
            }
        }
        while (!bk.empty()) {
            ft.add(bk.peek());
            bk.pop();
        }
        System.out.print(ft.stream().map(String::valueOf).collect(Collectors.joining("")));
        sc.close();
    }
    // Biden
}
