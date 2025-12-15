import java.util.Scanner;

public class catdoi {
    public static String convert_(String x) {
        int f = 1;
        for (int i = 0; i < x.length(); i++) {
            if (x.charAt(i) != '0' && x.charAt(i) != '8' && x.charAt(i) != '9')
                f = 0;
            if (x.charAt(i) != '0' && x.charAt(i) != '1' && x.charAt(i) != '8' && x.charAt(i) != '9')
                return "INVALID";
        }
        if (f == 1)
            return "INVALID";
        return x.replace('8', '0').replace('9', '0').replaceFirst("^0+(?!$)", "");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            long a = sc.nextLong();
            String x = Long.toString(a);
            System.out.println(convert_(x));
        }
        sc.close();
    }
    // Biden
}