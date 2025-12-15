import java.util.*;
import java.io.*;

class SV {
    private String ma, ten, lop,                                                                                                                                                                                                                                                                                                                                   ngaysinh;
    private double gpa;
    private static int i = 1;
    public SV(String ten, String lop, String ngaysinh, double gpa) {
        this.ma = String.format("B20DCCN%03d", i++);
        this.ten = sunsun50(ten);
        this.lop = lop;
        this.ngaysinh = sunsun40(ngaysinh);
        this.gpa = gpa;
    }
    private String sunsun50(String name) {
        String res = new String();
        String[] w = name.trim().toLowerCase().split("\\s+");
        for (int i = 0; i < w.length; i++) {
            res += w[i].substring(0, 1).toUpperCase() + w[i].substring(1) + " ";
        }
        return res.trim();
    }
    private String sunsun40(String date) {
        StringBuilder res = new StringBuilder(date);
        if (res.charAt(1) == '/')
            res.insert(0, '0');
        if (res.charAt(4) == '/')
            res.insert(3, '0');
        return res.toString();
    }
    @Override
    public String toString(){
        return ma + " " + ten + " " + lop + " " + ngaysinh + " " + String.format("%.2f", gpa);
    }
}

public class chuanhoadanhsachsinhvien {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("SINHVIEN.in"));
        int n = sc.nextInt();
        SV[] a = new SV[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new SV(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextDouble());
        }
        for (int i = 0; i < n; i++) {
            System.out.println(a[i]);
        }
        sc.close();
    }
    // Biden
}
