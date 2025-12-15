import java.util.*;

class CLB {
    private String id, ten;
    private long ve;
    public CLB(String id, String ten, long ve) {
        this.id = id;
        this.ten = ten;
        this.ve = ve;
    }
    public String getId() {
        return id;
    }
    public long getVe() {
        return ve;
    }
    @Override
    public String toString() {
        return ten;
    }
}

class TranDau {
    private String id;
    private long sl, doanhthu;
    private CLB clb;
    public TranDau(String id, long sl) {
        this.id = id;
        this.sl = sl;
    }
    public String getId() {
        return id;
    }
    public CLB getClb() {
        return clb;
    }
    public void setClb(CLB clb) {
        this.clb = clb;
        this.doanhthu = calcDoanhThu();
    }
    public long getDoanhthu() {
        return doanhthu;
    }
    private long calcDoanhThu() {
        return sl * clb.getVe();
    }
    @Override
    public String toString() {
        return  id + " " + clb + " " + doanhthu;
    }
    
}

public class caulacbobongda2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        CLB[] a = new CLB[n];
        Map<String, CLB> mp = new HashMap<>();
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new CLB(sc.nextLine(), sc.nextLine(), sc.nextLong());
            mp.put(a[i].getId(), a[i]);
        }
        int q = sc.nextInt();
        TranDau[] b = new TranDau[q];
        for (int i = 0; i < q; i++) {
            b[i] = new TranDau(sc.next(), sc.nextLong());
            b[i].setClb(mp.get(b[i].getId().substring(1, 3)));
        }
        Arrays.sort(b, (TranDau o1, TranDau o2) -> {
            if (o1.getDoanhthu() == o2.getDoanhthu()) 
                return o1.getClb().toString().compareTo(o2.getClb().toString());
            return -Long.compare(o1.getDoanhthu(), o2.getDoanhthu());
        });
        for (int i = 0; i < q; i++) {
            System.out.println(b[i]);
        }
        sc.close();
    }
    // Biden
}
