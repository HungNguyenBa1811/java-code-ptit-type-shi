import java.util.*;

class NhanVien {
    private String id, name, position;
    private long lcb, workday, luongthang, tamung, phucap, remain;
    static int i = 1;
    public NhanVien(String name, String position, long lcb, long workday) {
        this.id = String.format("NV%02d", i++);
        this.name = name;
        this.position = position;
        this.lcb = lcb;
        this.workday = workday;
        this.luongthang = calcLuongthang();
        this.phucap = calcPhucap();
        this.tamung = calcTamung();
        this.remain = calcRemain();
    }
    public long getAll() {
        return luongthang + phucap;
    }
    public long calcLuongthang() {
        return this.lcb * this.workday;
    }
    public long calcPhucap() {
        if (this.position.equals("GD")) return 500;
        if (this.position.equals("PGD")) return 400;
        if (this.position.equals("TP")) return 300;
        if (this.position.equals("KT")) return 250;
        return 100;
    }
    public long calcTamung() {
        if (1.0 * (phucap + luongthang) * 2 / 3 < 25000)
            return (long) Math.round(1.0 * (phucap + luongthang) * 2 / 3 / 1000) * 1000;
        return 25000;
    }
    public long calcRemain() {
        return phucap + luongthang - tamung;
    }
    @Override
    public String toString() {
        return String.format("%s %s %d %d %d %d", id, name, phucap, luongthang, tamung, remain);
    }
    
}

public class sapxepnhanvientheothunhap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        NhanVien[] a = new NhanVien[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new NhanVien(sc.nextLine(), sc.next(), sc.nextLong(), sc.nextLong());
        }
        Arrays.sort(a, (NhanVien o1, NhanVien o2) -> {
            return -Long.compare(o1.getAll(), o2.getAll());
        });
        for (int i = 0; i < n; i++) {
            System.out.println(a[i]);
        }
        sc.close();
    }
    // Biden
}
