import java.util.*;
import java.io.*;

class SV {
    private String ma, ten, lop, email;
    public SV(String ma, String ten, String lop, String email) {
        this.ma = ma;
        this.ten = sunsun50(ten);
        this.lop = lop;
        this.email = email;
    }
    private String sunsun50(String name) {
        String res = new String();
        String[] w = name.trim().toLowerCase().split("\\s+");
        for (int i = 0; i < w.length; i++) {
            res += w[i].substring(0, 1).toUpperCase() + w[i].substring(1) + " ";
        }
        return res.trim();
    }
    public String getMa() {
        return ma;
    }
    public String getTen() {
        return ten;
    }
    public String getLop() {
        return lop;
    }
    public String getEmail() {
        return email;
    }
    @Override
    public String toString() {
        return ma + " " + ten;
    }
}

class MH {
    private String ma, ten;
    private int tinchi;
    public MH(String ma, String ten, int tinchi) {
        this.ma = ma;
        this.ten = ten;
        this.tinchi = tinchi;
    }
    public String getMa() {
        return ma;
    }
    public String getTen() {
        return ten;
    }
    public int getTinchi() {
        return tinchi;
    }
    @Override
    public String toString() {
        return ma + " " + ten;
    }
}

class BD {
    private SV sv;
    private MH mh;
    private String masv, mamh;
    private double diem;
    public BD(String masv, String mamh, double diem) {
        this.masv = masv;
        this.mamh = mamh;
        this.diem = diem;
    }
    public SV getSv() {
        return sv;
    }
    public MH getMh() {
        return mh;
    }
    public void setSv(SV sv) {
        this.sv = sv;
    }
    public void setMh(MH mh) {
        this.mh = mh;
    }
    public String getMasv() {
        return masv;
    }
    public String getMamh() {
        return mamh;
    }
    public double getDiem() {
        return diem;
    }
    private String huzano(double value) {
        String s = String.format("%.1f", value);
        if (s.endsWith(".0")) {
            return s.substring(0, s.length() - 2); 
        }
        return s;
    }
    @Override
    public String toString() {
        return String.format("%s %s %s", sv.toString(), mh.toString(), huzano(diem));
    }
    
}


public class bangdiemtheolop {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("SINHVIEN.in"));
        Scanner sd = new Scanner(new File("MONHOC.in"));
        Scanner se = new Scanner(new File("BANGDIEM.in"));
        int n = sc.nextInt();
        sc.nextLine();
        Map<String, SV> mp = new HashMap<>();
        while (n-- > 0) {
            SV x = new SV(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine());
            mp.put(x.getMa(), x);
        }
        int m = sd.nextInt();
        Map<String, MH> mq = new HashMap<>();
        while (m-- > 0) {
            sd.nextLine();
            MH x = new MH(sd.nextLine(), sd.nextLine(), sd.nextInt());
            mq.put(x.getMa(), x);
        }
        int p = se.nextInt();
        ArrayList<BD> a = new ArrayList<>();
        while (p-- > 0) {
            BD x = new BD(se.next(), se.next(), se.nextDouble());
            x.setSv(mp.get(x.getMasv()));
            x.setMh(mq.get(x.getMamh()));
            a.add(x);
        }
        Collections.sort(a, (o1, o2) -> {
            if (o1.getMamh().equals(o2.getMamh())) 
                return o1.getMasv().compareTo(o2.getMasv());
            return o1.getMamh().compareTo(o2.getMamh());
        });
        int q = se.nextInt();
        while (q-- > 0) {
            String s = se.next();
            System.out.println("BANG DIEM lop " + s + ":");
            for (BD x : a) {
                if (x.getSv().getLop().equals(s)) {
                    System.out.println(x);
                }
            }
        }
        sc.close();
        sd.close();
        se.close();
    }
    // Biden
}
