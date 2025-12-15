import java.util.*;

class MH {
    private String id, name, unit;
    private Long in, count, shipping, total, sell;
    static int i = 1;
    public MH(String name, String unit, Long in, Long count) {
        this.id = String.format("MH%02d", i++);
        this.name = name;
        this.unit = unit;
        this.in = in;
        this.count = count;
        calcShipping();
        calcTotal();
        calcSell();
    }
    public void calcShipping() {
        this.shipping = (long) Math.round(1.0 * (in * count * 5) / 100);
    }
    public void calcTotal() {
        this.total = (long) Math.round(in * count + shipping);
    }
    public void calcSell() {
        this.sell = (long) Math.round(1.0 * (total * 2) / 100) + total;
        this.sell = (long) Math.ceil(1.0 * this.sell / count / 100) * 100;
    }
    public Long getSell() {
        return sell;
    }
    @Override
    public String toString() {
        return String.format("%s %s %s %d %d %d", id, name, unit, shipping, total, sell);
    }
}

public class tinhgiaban2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        MH[] a = new MH[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new MH(sc.nextLine(), sc.nextLine(), sc.nextLong(), sc.nextLong());
        }
        Arrays.sort(a, (MH o1, MH o2) -> -Long.compare(o1.getSell(), o2.getSell()));
        for (int i = 0; i < n; i++) {
            System.out.println(a[i]);
        }
        sc.close();
    }
    // Biden
}
