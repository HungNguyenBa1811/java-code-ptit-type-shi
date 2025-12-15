import java.util.*;

class NhanVien {
    private String id, name, position;
    private long lcb, workday, luongthang, thuong, phucap, total;
    static int i = 1;
    public NhanVien(String name, long lcb, long workday, String position) {
        this.id = String.format("NV%02d", i++);
        this.name = name;
        this.position = position;
        this.lcb = lcb;
        this.workday = workday;
        this.luongthang = calcLuongthang();
        this.thuong = calcThuong();
        this.phucap = calcPhucap();
        this.total = calcAll();
    }
    public long getTotal() {
        return this.total;
    }
    public long calcLuongthang() {
        return this.lcb * this.workday;
    }
    public long calcThuong() {
        if (workday >= 25) return this.luongthang / 5;
        if (workday >= 22) return this.luongthang / 10;
        return 0;
    }
    public long calcPhucap() {
        if (position.equals("GD")) return 250000;
        if (position.equals("PGD")) return 200000;
        if (position.equals("TP")) return 180000;
        if (position.equals("NV")) return 150000;
        return 0;
    }
    public long calcAll() {
        return luongthang + thuong + phucap;
    }
    @Override
    public String toString() {
        return String.format("%s %s %d %d %d %d", id, name, luongthang, thuong, phucap, total);
    }
    
}

public class sapxepbangtinhcong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        NhanVien[] a = new NhanVien[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new NhanVien(sc.nextLine(), sc.nextLong(), sc.nextLong(), sc.next());
        }
        Arrays.sort(a, (NhanVien o1, NhanVien o2) -> {
            return -Long.compare(o1.getTotal(), o2.getTotal());
        });
        for (int i = 0; i < n; i++) {
            System.out.println(a[i]);
        }
        sc.close();
    }
    // Biden
}