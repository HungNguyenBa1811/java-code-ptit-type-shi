import java.util.*;

public class toanlopba {
    static String s;
    static StringBuilder x;
    static char oprt[] = { '+', '-', '*', '/' };
    static boolean ok;
    static boolean check() {
        int a = (x.charAt(0) - '0') * 10 + x.charAt(1) - '0';
        int b = (x.charAt(5) - '0') * 10 + x.charAt(6) - '0';
        int c = (x.charAt(10) - '0') * 10 + x.charAt(11) - '0';

        if (x.charAt(3) == oprt[0])
            return a + b == c;
        if (x.charAt(3) == oprt[1])
            return a - b == c;
        if (x.charAt(3) == oprt[2])
            return a * b == c;
        return a / b == c;
    }

    static void Try(int i){
        if(ok) return;
        if(i == s.length()){
            if(check()){
                ok = true;
                System.out.println(x.toString());
            }
            return;
        }
        if(s.charAt(i) != '?') Try(i + 1);
        else {
            if(i == 3){
                for(int j = 0; j < 4; j++){
                    x.setCharAt(i, oprt[j]);
                    Try(i + 1);
                }
            } else {
                for(int j = 0; j <= 9; j++){
                    if(j == 0 && (i == 0 || i == 5 || i == 10)) continue;
                    x.setCharAt(i, (char) ('0' + j));
                    Try(i + 1);
                }
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        sc.nextLine();
        while (T-- > 0) {
            s = sc.nextLine();
            x = new StringBuilder(s);
            ok = false;
            Try(0);
            if(!ok) System.out.println("WRONG PROBLEM!");
        }
        sc.close();
    }
    // Biden
}
