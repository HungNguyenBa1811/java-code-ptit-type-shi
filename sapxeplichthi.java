import java.util.*;
import java.io.*;

class MT {
    private String ma, ten, ht;
    public MT(String ma, String ten, String ht) {
        this.ma = ma;
        this.ten = ten;
        this.ht = ht;
    }
    public String getMa() {
        return ma;
    }
    public String getTen() {
        return ten;
    }
    public String getHt() {
        return ht;
    }
    @Override
    public String toString() {
        return String.format("%s", ten);
    }
}

class CT {
    private String ma, ngay, gio, phong, sortkey;
    private static int i = 1;
    public CT(String ngay, String gio, String phong) {
        this.ma = String.format("C%03d", i++);
        this.ngay = ngay;
        this.gio = gio;
        this.phong = phong;
        this.sortkey = calcSortkey();
    }
    public String getMa() {
        return ma;
    }
    public String getNgay() {
        return ngay;
    }
    public String getGio() {
        return gio;
    }
    public String getPhong() {
        return phong;
    }
    public String getSortkey() {
        return sortkey;
    }
    private String calcSortkey() {
        String[] w = ngay.split("/");
        return String.format("%04d/%02d/%04d %s", Integer.parseInt(w[2]), Integer.parseInt(w[1]), Integer.parseInt(w[0]), gio);
    }
    @Override
    public String toString() {
        return String.format("%s %s %s", ngay, gio, phong);
    }
}

class LT {
    private String mact, mamt, nhom;
    private int sosv;
    private CT ct;
    private MT mt;
    public LT(String mact, String mamt, String nhom, int sosv) {
        this.mact = mact;
        this.mamt = mamt;
        this.nhom = nhom;
        this.sosv = sosv;
    }
    public String getMact() {
        return mact;
    }
    public String getMamt() {
        return mamt;
    }
    public String getNhom() {
        return nhom;
    }
    public int getSosv() {
        return sosv;
    }
    public CT getCt() {
        return ct;
    }
    public MT getMt() {
        return mt;
    }
    public void setCt(CT ct) {
        this.ct = ct;
    }
    public void setMt(MT mt) {
        this.mt = mt;
    }
    @Override
    public String toString() {
        return String.format("%s %s %s %d", ct.toString(), mt.toString(), nhom, sosv);
    }
}

public class sapxeplichthi {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("MONTHI.in"));
        Scanner sd = new Scanner(new File("CATHI.in"));
        Scanner se = new Scanner(new File("LICHTHI.in"));
        int n = sc.nextInt();
        sc.nextLine();
        Map<String, MT> mp = new HashMap<>();
        while (n-- > 0) {
            MT x = new MT(sc.nextLine(), sc.nextLine(), sc.nextLine());
            mp.put(x.getMa(), x);
        }
        int m = sd.nextInt();
        sd.nextLine();
        Map<String, CT> mq = new HashMap<>();
        while (m-- > 0) {
            CT x = new CT(sd.nextLine(), sd.nextLine(), sd.nextLine());
            mq.put(x.getMa(), x);
        }
        int p = se.nextInt();
        ArrayList<LT> a = new ArrayList<>();
        while (p-- > 0) {
            LT x = new LT(se.next(), se.next(), se.next(), se.nextInt());
            x.setMt(mp.get(x.getMamt()));
            x.setCt(mq.get(x.getMact()));
            a.add(x);
        }
        Collections.sort(a, (o1, o2) -> {
            if (o1.getCt().getSortkey().equals(o2.getCt().getSortkey())) 
                return o1.getMact().compareTo(o2.getMact());
            return o1.getCt().getSortkey().compareTo(o2.getCt().getSortkey());
        });
        for (LT x : a)
            System.out.println(x);
        sc.close();
        sd.close();
        se.close();
    }
    // Biden
}