import java.util.*;
import java.io.*;

class TienDien {
    private String ma, ten, loai; 
    @SuppressWarnings("unused")
    private long cscu, csmoi, sodien, dinhmuc, tdm, tvdm, vat, tong;
    private static int i = 1;
    public TienDien(String ten, String loai, long cscu, long csmoi) {
        this.ma = String.format("KH%02d", i++);
        this.ten = sunsun50(ten);
        this.loai = loai;
        this.cscu = cscu;
        this.csmoi = csmoi;
        this.sodien = csmoi - cscu;
        this.dinhmuc = calcDinhmuc();
        this.tdm = calcTdm();
        this.tvdm = calcTvdm();
        this.vat = calcVat();
        this.tong = calcTong();
    }
    private long calcDinhmuc() {
        if (loai.equals("A")) return 100;
        if (loai.equals("B")) return 500;
        return 200;
    }
    private long calcTdm() {
        return Math.min(sodien, dinhmuc) * 450;
    }
    private long calcTvdm() {
        return Math.max(sodien - dinhmuc, 0) * 1000;
    }
    private long calcVat() {
        return (long) (tvdm * 0.05);
    }
    private long calcTong() {
        return tdm + tvdm + vat;
    }
    private String sunsun50(String name) {
        String res = new String();
        String[] w = name.trim().toLowerCase().split("\\s+");
        for (int i = 0; i < w.length; i++) {
            res += w[i].substring(0, 1).toUpperCase() + w[i].substring(1) + " ";
        }
        return res.trim();
    }
    public long getTong() {
        return tong;
    }
    @Override
    public String toString() {
        return String.format("%s %s %d %d %d %d", ma, ten, tdm, tvdm, vat, tong);
    }
    
}

public class tinhtiendien_ {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("KHACHHANG.in"));
        int n = sc.nextInt();
        TienDien[] a = new TienDien[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new TienDien(sc.nextLine(), sc.next(), sc.nextLong(), sc.nextLong());
        }
        Arrays.sort(a, (TienDien o1, TienDien o2) -> {
            return -Long.compare(o1.getTong(), o2.getTong());
        });
        for (int i = 0; i < n; i++) {
            System.out.println(a[i]);
        }
        sc.close();
    }
    // Biden
}
