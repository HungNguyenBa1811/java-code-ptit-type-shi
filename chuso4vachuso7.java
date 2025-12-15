import java.util.Scanner;
public class chuso4vachuso7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int cnt = 0;
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == '4' || s.charAt(i) == '7') cnt++;
        }
        System.out.print((cnt == 4 || cnt == 7) ? "YES" : "NO");
        sc.close();
    }
    // Biden
}