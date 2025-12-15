import java.util.*;
import java.io.*;

class SV {
    private String ma, ten, sdt, email, sortkey;
    public SV(String ma, String ten, String sdt, String email) {
        this.ma = ma;
        this.ten = ten;
        this.sdt = sdt;
        this.email = email;
        resolver();
    }
    private void resolver() {
        String[] w = ten.split("\\s+");
        this.sortkey = w[w.length - 1];
        this.sortkey += w[0];
        for (int i = 1; i < w.length - 1; i++)
            this.sortkey += w[i];
        this.sortkey += ma;
    }
    public String getSortkey() {
        return sortkey;
    }
    @Override
    public String toString() {
        return ma + " " + ten + " " + sdt + " " + email;
    }

}

public class sapxepdanhsachsinhvien {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("SINHVIEN.in"));
        int n = sc.nextInt();
        sc.nextLine();
        SV[] a = new SV[n];
        for (int i = 0; i < n; i++) {
            a[i] = new SV(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine());
        }
        Arrays.sort(a, (SV o1, SV o2) -> o1.getSortkey().compareTo(o2.getSortkey()));
        for (int i = 0; i < n; i++)
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
