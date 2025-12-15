import java.util.*;
import java.io.*;

public class chuanhoaxauhotentrongfile {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("DATA.in"));
        while (true) {
            String s = sc.nextLine().toLowerCase();
            if (s.equals("end")) break;
            String[] w = s.trim().split("\\s+");
            for(String x : w) {
                System.out.print(x.substring(0, 1).toUpperCase() + x.substring(1) + " ");
            }
            System.out.println();
        }
        sc.close();
    }
    // Biden
}