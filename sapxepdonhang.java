import java.util.*;

class DonHang {
    private String name, id, stt;
    private long dongia, soluong, giamgia, ttien;
    public DonHang(String name, String id, long dongia, long soluong) {
        this.name = name;
        this.id = id;
        this.dongia = dongia;
        this.soluong = soluong;
        this.stt = calcStt();
        this.giamgia = calcGiamgia();
        this.ttien = calcTtien();
    }
    public String getStt() {
        return stt;
    }
    private String calcStt() {
        return id.substring(1, 4);
    }
    private long calcGiamgia() {
        if (id.endsWith("1")) return (long) Math.round(1.0 * dongia * soluong * 50 / 100);
        return (long) Math.round(1.0 * dongia * soluong * 30 / 100);
    }
    private long calcTtien() {
        return dongia * soluong - giamgia;
    }
    @Override
    public String toString() {
        return name + " " + id + " " + stt + " " + giamgia + " " + ttien;
    }
}

public class sapxepdonhang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        DonHang[] a = new DonHang[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new DonHang(sc.nextLine(), sc.next(), sc.nextLong(), sc.nextLong());
        }
        Arrays.sort(a, (DonHang o1, DonHang o2) -> {
            return o1.getStt().compareTo(o2.getStt());
        });
        for (int i = 0; i < n; i++)
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
