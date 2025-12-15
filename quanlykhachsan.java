import java.util.*;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

class PH {
    private String ma, ten;
    private double dongia, phipv;
    public PH(String ma, String ten, double dongia, double phipv) {
        this.ma = ma;
        this.ten = ten;
        this.dongia = dongia;
        this.phipv = phipv;
    }
    public String getMa() {
        return ma;
    }
    public String getTen() {
        return ten;
    }
    public double getDongia() {
        return dongia;
    }
    public double getPhipv() {
        return phipv;
    }
}

class KH {
    private String ma, ten, maph, ngayden, ngaydi;
    private int songay;
    private double giamgia, tong;
    private PH ph;
    private static int i = 1;
    public KH(String ten, String maph, String ngayden, String ngaydi) {
        this.ma = String.format("KH%02d", i++);
        this.ten = ten;
        this.maph = maph;
        this.ngayden = ngayden;
        this.ngaydi = ngaydi;
        this.songay = calcSongay();
        this.giamgia = calcGiamgia();
    }
    public int getSongay() {
        return songay;
    }
    public PH getPh() {
        return ph;
    }
    public String getMaph() {
        return maph;
    }
    public void setPh(PH ph) {
        this.ph = ph;
        this.tong = calcTong();
    }
    private int calcSongay() {
        DateTimeFormatter fo = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate den = LocalDate.parse(ngayden, fo);
        LocalDate di = LocalDate.parse(ngaydi, fo);
        int res = (int) ChronoUnit.DAYS.between(den, di);
        return (res == 0) ? 1 : res;
    }
    private double calcGiamgia() {
        if (songay > 30) return 0.06;
        if (songay >= 20) return 0.04;
        if (songay >= 10) return 0.02;
        return 0;
    }
    private double calcTong() {
        double price = ph.getDongia() * 1.0 * songay;
        price = price * (1.0 - giamgia);
        double dv = price * ph.getPhipv();
        double res = price + dv;
        return res;
    }
    @Override
    public String toString() {
        return String.format("%s %s %s %d %.2f", ma, ten, maph, songay, tong);
    }
}

public class quanlykhachsan {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("DATA.in"));
        int n = sc.nextInt();
        ArrayList<PH> b = new ArrayList<>();
        while (n-- > 0) {
            PH ph = new PH(sc.next(), sc.next(), sc.nextDouble(), sc.nextDouble());
            b.add(ph);
        }
        int m = sc.nextInt();
        sc.nextLine();
        ArrayList<KH> a = new ArrayList<>();
        while (m-- > 0) {
            sc.nextLine();
            KH x = new KH(sc.nextLine(), sc.next(), sc.next(), sc.next());
            for (PH y : b) {
                if (y.getMa().equals(x.getMaph().substring(2, 3))) {
                    x.setPh(y);
                    break;
                }
            }
            a.add(x);
        }
        Collections.sort(a, (o1, o2) -> -Integer.compare(o1.getSongay(), o2.getSongay()));
        for (KH x : a) {
            System.out.println(x);
        }
        sc.close();
    }
    // Biden
}