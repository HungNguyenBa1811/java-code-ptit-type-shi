import java.util.*;
import java.io.*;

public class timvitrixaucon {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("STRING.in")); 
        int T = sc.nextInt();
        while (T-- > 0) {
            String s1 = sc.next();
            String s2 = sc.next();
            int idx = s1.indexOf(s2);
            while (idx != -1) {
                System.out.print((idx + 1) + " ");
                idx = s1.indexOf(s2, idx + 1);
            }
            System.out.println();
        }
        sc.close();
    }
    // Biden
}
