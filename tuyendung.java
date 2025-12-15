import java.util.*;

class TS {
    private String id, name, kq;
    private double lt, th, tb;
    private static int i = 1;
    public TS(String name, double lt, double th) {
        this.id = String.format("TS%02d", i++);
        this.name = name;
        this.lt = chuanHoaDiem(lt);
        this.th = chuanHoaDiem(th);
        this.tb = calcTb();
        this.kq = calcKq();
    }
    private double chuanHoaDiem(double n) {
        while (n > 10) n /= 10.0;
        return n;
    }
    private double calcTb() {
        return (lt + th) / 2;
    }
    private String calcKq() {
        if (tb > 9.5) return "XUAT SAC";
        if (tb >= 8.0) return "DAT";
        if (tb > 5.0) return "CAN NHAC";
        return "TRUOT";
    }
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getKq() {
        return kq;
    }
    public double getLt() {
        return lt;
    }
    public double getTh() {
        return th;
    }
    public double getTb() {
        return tb;
    }
    @Override
    public String toString() {
        return String.format("%s %s %.2f %s", id, name, tb, kq);
    }
}

public class tuyendung {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        TS[] a = new TS[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new TS(sc.nextLine(), sc.nextDouble(), sc.nextDouble());
        }
        Arrays.sort(a, (TS o1, TS o2) -> -Double.compare(o1.getTb(), o2.getTb()));
        for (int i = 0; i < n; i++)
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
