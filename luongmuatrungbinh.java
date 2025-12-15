import java.util.*;

class LuongMua {
    @SuppressWarnings("unused")
    private String ma, ten, batdau, ketthuc;
    @SuppressWarnings("unused")
    private double doduoc, tongdoduoc, tongtg;
    private static int i = 1;
    public LuongMua(String ten, String batdau, String ketthuc, double doduoc) {
        this.ten = ten;
        this.batdau = batdau;
        this.ketthuc = ketthuc;
        this.doduoc = doduoc;
        this.tongdoduoc = doduoc;
        this.tongtg = strtomin(ketthuc) - strtomin(batdau);
    }
    private double strtomin(String s) {
        String[] w = s.split(":");
        return (double) (Integer.parseInt(w[0]) * 60 + Integer.parseInt(w[1]));
    }
    public void addTong(double ododuoc, double otongtg) {
        tongdoduoc += ododuoc;
        tongtg += otongtg;
    }
    public String getMa() {
        return ma;
    }
    public String getTen() {
        return ten;
    }
    public double getTongdoduoc() {
        return tongdoduoc;
    }
    public double getTongtg() {
        return tongtg;
    }
    public void setMa() {
        this.ma = String.format("T%02d", i++);
    }
    @Override
    public String toString() {
        return String.format("%s %s %.2f", ma, ten, tongdoduoc / (tongtg / 60));
    }
}

public class luongmuatrungbinh {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<LuongMua> a = new ArrayList<>();
        Map<String, Boolean> mp = new HashMap<>();
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            LuongMua x = new LuongMua(sc.nextLine(), sc.next(), sc.next(), sc.nextInt());
            if (mp.getOrDefault(x.getTen(), true)) {
                x.setMa();
                a.add(x);
                mp.put(x.getTen(), false);
                // System.out.println("ADDED: " + x);
            } else {
                for (LuongMua u : a) {
                    if (u.getTen().equals(x.getTen())) {
                        u.addTong(x.getTongdoduoc(), x.getTongtg());
                        // System.out.println("UPDATED: " + x);
                        break;
                    }
                }
            }
        }
        for (LuongMua x : a) {
            if (!mp.get(x.getTen())) {
                System.out.println(x);
                mp.put(x.getTen(), true);
            }
        }
        sc.close();
    }
    // Biden
}
