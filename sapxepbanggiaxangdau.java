import java.util.*;

class XD {
    private String id, ten;
    private long sl, dongia, thue_l, total;
    private double thue;
    public XD(String id, long sl) {
        this.id = id;
        this.sl = sl;
        resolver();
        this.ten = calcTen();
        this.thue_l = calcThue();
        this.total = calcTotal();
    }
    private String calcTen() {
        String s = id.substring(id.length() - 2);
        if (s.equals("TN")) {
            this.thue = 0;
            return "Trong Nuoc";
        }
        if (s.equals("BP")) return "British Petro";
        if (s.equals("ES")) return "Esso";
        if (s.equals("SH")) return "Shell";
        if (s.equals("CA")) return "Castrol";
        if (s.equals("MO")) return "Mobil";
        return s;
    }
    private void resolver() {
        char c = id.charAt(0);
        switch (c) {
            case 'X':
                this.dongia = 128000;
                this.thue = 3;
                break;
            case 'D':
                this.dongia = 11200;
                this.thue = 3.5;
                break;
            case 'N':
                this.dongia = 9700;
                this.thue = 2;
                break;
            default:
                break;
        }
    }
    private long calcThue() {
        return (long) Math.round(1.0 * dongia * sl * thue / 100);
    }
    private long calcTotal() {
        return dongia * sl + thue_l;
    }
    public long getTotal() {
        return total;
    }
    @Override
    public String toString() {
        return id + " " + ten + " " + dongia + " " + thue_l + " " + total;
    }
}

public class sapxepbanggiaxangdau {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        XD[] a = new XD[n];
        for (int i = 0; i < n; i++) 
            a[i] = new XD(sc.next(), sc.nextLong());
        Arrays.sort(a, (XD o1, XD o2) -> {
            return -Long.compare(o1.getTotal(), o2.getTotal());
        });
        for (int i = 0; i < n; i++) 
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
