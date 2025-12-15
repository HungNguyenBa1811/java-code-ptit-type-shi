import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

class HD {
    private String ma, ten, sphong, ngaynhan, ngaytra;
    private int tiendvu, sngay, ttien, giatang;
    private static int i = 1;
    public HD(String ten, String sphong, String ngaynhan, String ngaytra, int tiendvu) {
        this.ma = String.format("KH%02d", i++);
        this.ten = ten;
        this.sphong = sphong;
        this.ngaynhan = ngaynhan;
        this.ngaytra = ngaytra;
        this.tiendvu = tiendvu;
        this.sngay = calcSngay();
        this.giatang = calcGiatang();
        this.ttien = calcTtien();
    }
    private int calcSngay() {
        DateTimeFormatter fm = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate ds = LocalDate.parse(ngaynhan, fm);
        LocalDate de = LocalDate.parse(ngaytra, fm);
        return (int) Math.abs(ChronoUnit.DAYS.between(ds, de)) + 1;
    }
    private int calcGiatang() {
        String res = sphong.substring(0, 1);
        if (res.equals("1")) return 25;
        if (res.equals("2")) return 34;
        if (res.equals("3")) return 50;
        return 80;
    }
    private int calcTtien() {
        return giatang * sngay + tiendvu;
    }
    public int getTtien() {
        return ttien;
    }
    @Override
    public String toString() {
        return String.format("%s %s %s %d %d", ma, ten.trim(), sphong, sngay, ttien);
    }
}

public class hoadonkhachsan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        HD[] a = new HD[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new HD(sc.nextLine(), sc.next(), sc.next(), sc.next(), sc.nextInt());
        }
        Arrays.sort(a, (HD o1, HD o2) -> -Integer.compare(o1.getTtien(), o2.getTtien()));
        for (int i = 0; i < n; i++)
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
