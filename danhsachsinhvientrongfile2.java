import java.util.*;
import java.io.*;

class SV2{
    private String ma, ten, lop,                                                                                                                                                                                                                                                                                                                                   ngaysinh;
    private double gpa;
    private static int i = 1;

    public SV2(String ten, String lop, String ngaysinh, double gpa) {
        this.ma = String.format("B20DCCN%03d", i++);
        this.ten = ten;
        this.lop = lop;
        this.ngaysinh = chuanHoaNs(ngaysinh);
        this.gpa = gpa;
    }
    private String chuanHoaNs(String s) {
        StringBuilder x = new StringBuilder(s);
        if (x.charAt(1) == '/')
            x.insert(0, '0');
        if (x.charAt(4) == '/')
            x.insert(3, '0');
        return x.toString();
    }
    @Override
    public String toString(){
        return ma + " " + ten + " " + lop + " " + ngaysinh + " " + String.format("%.2f", gpa);
    }
    // Biden
}

public class danhsachsinhvientrongfile2 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("SV.in"));
        int n = sc.nextInt();
        SV2[] a = new SV2[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new SV2(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextDouble());
        }
        for (int i = 0; i < n; i++) {
            System.out.println(a[i]);
        }
        sc.close();
    }
    // Biden
}
