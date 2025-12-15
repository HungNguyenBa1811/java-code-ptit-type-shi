import java.util.*;
import java.io.*;

class MonHoc {
    private String ma, ten;
    private int tinchi;
    public MonHoc(String ma, String ten, int tinchi) {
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
}

class GiangDay {
    private String manhom, ma, tengv, phong;
    private int thu, kip;
    private MonHoc mh;
    private static int i = 1;
    public GiangDay(String ma, int thu, int kip, String tengv, String phong) {
        this.manhom = String.format("HP%03d", i++);
        this.ma = ma;
        this.tengv = tengv;
        this.phong = phong;
        this.thu = thu;
        this.kip = kip;
    }
    public String getMa() {
        return ma;
    }
    public String getTengv() {
        return tengv;
    }
    public String getPhong() {
        return phong;
    }
    public int getThu() {
        return thu;
    }
    public int getKip() {
        return kip;
    }
    public void addMH(MonHoc a) {
        this.mh = a;
    }
    public String getManhom() {
        return manhom;
    }
    public MonHoc getMh() {
        return mh;
    }
    @Override
    public String toString() {
        return String.format("%s %d %d %s %s", manhom, thu, kip, tengv, phong);
    }
}

public class lichgiangdaytheomonhoc {
    public static void main(String[] args) throws Exception {
        Scanner sc1 = new Scanner(new File("MONHOC.in"));
        Scanner sc2 = new Scanner(new File("LICHGD.in"));
        int n = sc1.nextInt();
        ArrayList<MonHoc> a = new ArrayList<>();
        Map<String, MonHoc> mp = new HashMap<>();
        while (n-- > 0) {
            sc1.nextLine();
            MonHoc x = new MonHoc(sc1.nextLine(), sc1.nextLine(), sc1.nextInt());
            a.add(x);
            mp.put(x.getMa(), x);
        }
        int m = sc2.nextInt();
        sc2.nextLine();
        ArrayList<GiangDay> b = new ArrayList<>();
        while (m-- > 0) {
            String ma = sc2.nextLine();
            int thu = sc2.nextInt();
            int kip = sc2.nextInt();
            sc2.nextLine();
            String tengv = sc2.nextLine();
            String lop = sc2.nextLine();
            GiangDay x = new GiangDay(ma, thu, kip, tengv, lop);
            b.add(x);
            x.addMH(mp.get(x.getMa()));
        }
        Collections.sort(b, (o1, o2) -> {
            if (o1.getThu() == o2.getThu()) {
                if (o1.getKip() == o2.getKip()) {
                    return o1.getTengv().compareTo(o2.getTengv());
                }
                return Integer.compare(o1.getKip(), o2.getKip());
            }
            return Integer.compare(o1.getThu(), o2.getThu());
        });
        String targ = sc2.nextLine();
        System.out.println("LICH GIANG DAY MON " + mp.get(targ).getTen() + ":");
        for (GiangDay x : b) {
            if (x.getMh().getMa().equals(targ)) {
                System.out.println(x);
            }
        }
        sc1.close();
        sc2.close();
    }
    // Biden
}