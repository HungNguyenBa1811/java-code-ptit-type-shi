import java.util.*;

class MH {
    private String id, name;
    private long price, count, percentck, ck, total;
    private static Map<String, Integer> mp = new HashMap<>();
    public MH(String name, long count, long price) {
        this.id = calcId(name);
        this.name = name;
        this.count = count;
        this.price = price;
        this.percentck = calcCk();
        this.ck = calcTotalCk();
        this.total = calcTotal();
    }
    public long getCk() {
        return ck;
    }
    public String calcId(String s) {
        String[] w = s.toLowerCase().split("\\s+");
        String res = w[0].substring(0, 1).toUpperCase() + w[1].substring(0, 1).toUpperCase();
        mp.put(res, mp.getOrDefault(res, 0) + 1);
        return String.format("%s%02d", res, mp.get(res));
    }
    public long calcCk() {
        if(count > 10) return 5;
        if(count >= 8) return 2;
        if(count >= 5) return 1;
        return 0;
    }
    public long calcTotalCk() {
        return (long) Math.round(1.0 * price * count * percentck / 100);
    }
    public long calcTotal() {
        return price * count - ck;
    }
    @Override
    public String toString() {
        return id + " " + name + " " + ck + " " + total;
    }
}

public class bangkenhapkhosapxeptheochietkhau {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        MH[] a = new MH[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new MH(sc.nextLine(), sc.nextLong(), sc.nextLong());
        }
        Arrays.sort(a, (MH o1, MH o2) -> {
            return -Long.compare(o1.getCk(), o2.getCk());
        });
        for (int i = 0; i < n; i++) {
            System.out.println(a[i]);
        }
        sc.close();
    }
    // Biden
}
