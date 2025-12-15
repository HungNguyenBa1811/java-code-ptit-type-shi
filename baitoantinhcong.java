import java.util.*;

class NhanVien {
    private String id, name, position;
    private long lcb, workday;
    public NhanVien(String id, String name, long lcb, long workday, String position) {
        this.id = id;
        this.name = name;
        this.position = position;
        this.lcb = lcb;
        this.workday = workday;
    }
    public long luongthang() {
        return lcb * workday;
    }
    public long thuong() {
        if (workday >= 25) return luongthang() / 5;
        if (workday >= 22) return luongthang() / 10;
        return 0;
    }
    public long phucap() {
        if (position.equals("GD")) return 250000;
        if (position.equals("PGD")) return 200000;
        if (position.equals("TP")) return 180000;
        if (position.equals("NV")) return 150000;
        return 0;
    }
    @Override
    public String toString() {
        return String.format("%s %s %d %d %d %d", id, name, luongthang(), thuong(), phucap(), luongthang() + thuong() + phucap());
    }
    
}

public class baitoantinhcong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        NhanVien a = new NhanVien("NV01", sc.nextLine(), sc.nextLong(), sc.nextLong(), sc.next());
        System.out.println(a);
        sc.close();
    }
    // Biden
}
