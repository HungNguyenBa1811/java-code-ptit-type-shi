import java.util.*;
import java.io.*;

class TS {
    private String ma, ten, dantoc, tthai;
    private double diem, tong;
    private int khuvuc;
    private static int i = 1;
    public TS(String ten, double diem, String dantoc, int khuvuc) {
        this.ma = String.format("TS%02d", i++);
        this.ten = sunsun50(ten);
        this.diem = diem;
        this.dantoc = dantoc;
        this.khuvuc = khuvuc;
        this.tong = calcTong();
        this.tthai = calcTthai();
    }
    private double calcTong() {
        double res = diem;
        if (!dantoc.toLowerCase().equals("kinh")) 
            res += 1.5;
        if (khuvuc == 1) return res + 1.5;
        if (khuvuc == 2) return res + 1;
        return res;
    }
    private String calcTthai() {
        if (tong < 20.5) return "Truot";
        return "Do";
    }
    public String getMa() {
        return ma;
    }
    public double getTong() {
        return tong;
    }
    private String sunsun50(String name) {
        String res = new String();
        String[] w = name.trim().toLowerCase().split("\\s+");
        for (int i = 0; i < w.length; i++) {
            res += w[i].substring(0, 1).toUpperCase() + w[i].substring(1) + " ";
        }
        return res.trim();
    }
    @Override
    public String toString() {
        return String.format("%s %s %.1f %s", ma, ten, tong, tthai);
    }
}

public class diemtuyensinh {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("THISINH.in"));
        int n = sc.nextInt();
        TS[] a = new TS[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            String ten = sc.nextLine();
            double diem = sc.nextDouble();
            sc.nextLine();
            String dantoc = sc.nextLine();
            int khuvuc = sc.nextInt();
            a[i] = new TS(ten, diem, dantoc, khuvuc);
        }
        Arrays.sort(a, (TS o1, TS o2) -> {
            if (o1.getTong() == o2.getTong())
                return o1.getMa().compareTo(o2.getMa());
            return -Double.compare(o1.getTong(), o2.getTong());
        });
        for (int i = 0; i < n; i++) 
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
