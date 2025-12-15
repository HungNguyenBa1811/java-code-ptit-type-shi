import java.util.*;

class TP {
    private String ma, ten;
    private long giacuoc;
    public TP(String ma, String ten, long giacuoc) {
        this.ma = ma;
        this.ten = ten;
        this.giacuoc = giacuoc;
    }
    public String getMa() {
        return ma;
    }
    public String getTen() {
        return ten;
    }
    public long getGiacuoc() {
        return giacuoc;
    }
}

class CG {
    private String thuebaogoi, batdau, ketthuc;
    private TP tp;
    private long sophut, tra;
    public CG(String thuebaogoi, String batdau, String ketthuc) {
        this.thuebaogoi = thuebaogoi;
        this.batdau = batdau;
        this.ketthuc = ketthuc;
        this.sophut = strtomin(ketthuc) - strtomin(batdau);
    }
    private long strtomin(String s) {
        String[] w = s.split(":");
        return Integer.parseInt(w[0]) * 60 + Integer.parseInt(w[1]);
    }
    public void calcTra() {    
        this.tra = sophut * tp.getGiacuoc();
    }
    public void setKM() {
        sophut = (long) Math.ceil(1.0 * sophut / 3);
    }
    public String getThuebaogoi() {
        return thuebaogoi;
    }
    public String getBatdau() {
        return batdau;
    }
    public String getKetthuc() {
        return ketthuc;
    }
    public long getTra() {
        return tra;
    }
    public void setTp(TP tp) {
        this.tp = tp;
    }
    @Override
    public String toString() {
        return String.format("%s %s %d %d", thuebaogoi, tp.getTen(), sophut, tra);
    }
}

public class tinhcuocdienthoaicodinh2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<TP> a = new ArrayList<>();
        while (n-- > 0) {
            sc.nextLine();
            a.add(new TP(sc.nextLine(), sc.nextLine(), sc.nextLong()));
        }
        int q = sc.nextInt();
        ArrayList<CG> b = new ArrayList<>();
        while (q-- > 0) {
            b.add(new CG(sc.next(), sc.next(), sc.next()));
        }
        for (CG x : b) {
            String tb = x.getThuebaogoi();
            if (tb.startsWith("0")) {
                for (TP y : a) {
                    if (y.getMa().equals(tb.substring(1, 3))) {
                        x.setTp(y);
                        break;
                    }
                }
            } else {
                x.setTp(new TP("BidenJr", "Noi mang", 800));
                x.setKM();
            }
            x.calcTra();
        }
        Collections.sort(b, (o1, o2) -> {
            return -Long.compare(o1.getTra(), o2.getTra());
        });
        for (CG x : b) {
            System.out.println(x);
        }
        sc.close();
    }
    // Biden
}
