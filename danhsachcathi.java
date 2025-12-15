import java.util.*;
import java.io.*;

class CaThi {
    private String ma, ngay, gio, phong, sortkey;
    private static int i = 1;
    public CaThi(String ngay, String gio, String phong) {
        this.ma = String.format("C%03d", i++);
        this.ngay = ngay;
        this.gio = gio;
        this.phong = phong;
        this.sortkey = calcSortkey();
    }
    private String calcSortkey() {
        String[] w1 = ngay.split("/");
        String[] w2 = gio.split(":");
        return String.format("%s/%s/%s-%s:%s-%s", w1[2], w1[1], w1[0], w2[0], w2[1], ma);
    }
    public String getSortkey() {
        return sortkey;
    }
    @Override
    public String toString() {
        return ma + " " + ngay + " " + gio + " " + phong;
    }
}

public class danhsachcathi {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("CATHI.in"));
        int n = sc.nextInt();
        sc.nextLine();
        CaThi[] a = new CaThi[n];
        for (int i = 0; i < n; i++) {
            a[i] = new CaThi(sc.nextLine(), sc.nextLine(), sc.nextLine());
        }
        Arrays.sort(a, (CaThi o1, CaThi o2) -> o1.getSortkey().compareTo(o2.getSortkey()));
        for (int i = 0; i < n; i++)
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
