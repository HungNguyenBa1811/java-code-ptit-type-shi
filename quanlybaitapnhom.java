import java.util.*;
import java.io.*;

class SV {
    private String ma, ten, sdt;
    public SV(String ma, String ten, String sdt) {
        this.ma = ma;
        this.ten = ten;
        this.sdt = sdt;
    }
    public String getMa() {
        return ma;
    }
    public String getTen() {
        return ten;
    }
    public String getSdt() {
        return sdt;
    }
    @Override
    public String toString() {
        return ma + " " + ten + " " + sdt;
    }
}

class BT {
    private int ma;
    private String ten;
    private static int i = 1;
    public BT(String ten) {
        this.ma = i++;
        this.ten = ten;
    }
    public int getMa() {
        return ma;
    }
    public String getTen() {
        return ten;
    }
    @Override
    public String toString() {
        return ma + " " + ten;
    }
}

class NHM {
    private SV sv;
    private BT bt;
    private String masv;
    private int nhom;
    public NHM(String masv, int nhom) {
        this.masv = masv;
        this.nhom = nhom;
    }
    public void addsv(SV s) {
        this.sv = s;
    }
    public void addbt(BT s) {
        this.bt = s;
    }
    public String getMasv() {
        return masv;
    }
    public int getNhom() {
        return nhom;
    }
    public SV getSv() {
        return sv;
    }
    @Override
    public String toString() {
        return String.format("%s %s", sv.toString(), bt.toString());
    }
}

public class quanlybaitapnhom {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("SINHVIEN.in"));
        Scanner sd = new Scanner(new File("BAITAP.in"));
        Scanner se = new Scanner(new File("NHOM.in"));
        int n = sc.nextInt();
        sc.nextLine();
        Map<String, SV> mp = new HashMap<>();
        for (int i = 0; i < n; i++) {
            SV x = new SV(sc.nextLine(), sc.nextLine(), sc.nextLine());
            mp.put(x.getMa(), x);
        }
        int m = sd.nextInt();
        sd.nextLine();
        Map<Integer, BT> mq = new HashMap<>();
        for (int i = 0; i < m; i++) {
            BT x = new BT(sd.nextLine());
            mq.put(x.getMa(), x);
        }
        ArrayList<NHM> a = new ArrayList<>();
        while (se.hasNext()) {
            NHM x = new NHM(se.next(), se.nextInt());
            x.addsv(mp.get(x.getMasv()));
            x.addbt(mq.get(x.getNhom()));
            a.add(x);
        }
        Collections.sort(a, (o1, o2) -> o1.getSv().getMa().compareTo(o2.getSv().getMa()));
        for (NHM x : a)
            System.out.println(x);
        sc.close();
        sd.close();
        se.close();
    }
    // Biden
}
