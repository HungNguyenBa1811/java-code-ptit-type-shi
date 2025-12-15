import java.util.*;

class MH {
    private String id;
    private long imp, exp, price, total, tax;
    public MH(String id, long imp) {
        this.id = id;
        this.imp = imp;
        calcExp();
        calcPrice();
        calcTotal();
        calcTax();
    }
    public String getId() {
        return id;
    }
    public long getTax() {
        return tax;
    }
    private void calcExp() {
        if (id.startsWith("A")) this.exp = (long) Math.round(1.0 * imp * 60 / 100);
        else if (id.startsWith("B")) this.exp = (long) Math.round(1.0 * imp * 70 / 100);
        return;
    }
    private void calcPrice() {
        if (id.endsWith("Y")) this.price = 110000;
        else if (id.endsWith("N")) this.price = 135000;
        return;
    }
    private void calcTotal() {
        this.total = exp * price;
    }
    private void calcTax() {
        if (id.startsWith("A")) {
            if (id.endsWith("Y")) this.tax = (long) Math.round(1.0 * total * 8 / 100);
            else if (id.endsWith("N")) this.tax = (long) Math.round(1.0 * total * 11 / 100);
        } else if (id.startsWith("B")) {
            if (id.endsWith("Y")) this.tax = (long) Math.round(1.0 * total * 17 / 100);
            else if (id.endsWith("N")) this.tax = (long) Math.round(1.0 * total * 22 / 100);
        }
    }
    @Override
    public String toString() {
        return id + " " + imp + " " + exp + " " + price + " " + total + " " + tax;
    }
}

public class lietkenhapxuathangtheonhom {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        MH[] a = new MH[n];
        for (int i = 0; i < n; i++)
            a[i] = new MH(sc.next(), sc.nextLong());
        Arrays.sort(a, (MH o1, MH o2) -> {
            return -Long.compare(o1.getTax(), o2.getTax());
        });
        String s = sc.next();
        for (int i = 0; i < n; i++)
            if (a[i].getId().startsWith(s))
                System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
