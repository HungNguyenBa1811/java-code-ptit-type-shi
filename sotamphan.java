import java.util.Scanner;
public class sotamphan {
    public static String solve(String x){
        for(int i = 0; i < x.length(); i++){
            if(x.charAt(i) != '0' && x.charAt(i) != '1' && x.charAt(i) != '2')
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