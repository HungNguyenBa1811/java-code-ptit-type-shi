import java.util.Scanner;
public class solienke {
    public static String solve(String s){
        for(int i = 1; i < s.length(); i++){
            if(Math.abs(s.charAt(i - 1) - s.charAt(i)) != 1)
                return "NO";
        }
        return "YES";
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            String s = sc.next();
            System.out.println(solve(s));
        }
        sc.close();
    }
    // Biden
}