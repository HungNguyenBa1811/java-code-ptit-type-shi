import java.util.*;

class FuHo {
    private String id, name, dob, rank;
    private double lt, th, extra;
    private int age, total;
    private static int i = 1;
    public FuHo(String name, String dob, double lt, double th) {
        this.id = String.format("PH%02d", i++);
        this.name = name;
        this.dob = dob;
        this.lt = lt;
        this.th = th;
        this.age = calcAge();
        this.extra = calcExtra();
        this.total = calcTotal();
        this.rank = calcRank();
    }
    private int calcAge() {
        return 2021 - Integer.parseInt(dob.substring(dob.length() - 4));
    }
    private double calcExtra() {
        if (lt >= 8 && th >= 8) return 1.0;
        if (lt >= 7.5 && th >= 7.5) return 0.5;
        return 0;
    }
    private int calcTotal() {
        int res = (int) Math.round((lt + th) / 2.0 + extra);
        return res > 10 ? 10 : res;
    }
    private String calcRank() {
        if (total >= 9) return "Xuat sac";
        if (total >= 8) return "Gioi";
        if (total >= 7) return "Kha";
        if (total >= 5) return "Trung binh";
        return "Truot";
    }
    public String getId() {
        return id;
    }
    public int getTotal() {
        return total;
    }
    @Override
    public String toString() {
        return id + " " + name + " " + age + " " +  total + " " + rank;
    }
}

public class sapxepketquaxettuyen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        FuHo[] a = new FuHo[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new FuHo(sc.nextLine(), sc.next(), sc.nextDouble(), sc.nextDouble());
        }
        Arrays.sort(a, (FuHo o1, FuHo o2) -> {
            if (o1.getTotal() == o2.getTotal())
                return o1.getId().compareTo(o2.getId());
            return -Integer.compare(o1.getTotal(), o2.getTotal());
        });
        for (int i = 0; i < n; i++) {
            System.out.println(a[i]);
        }
        sc.close();
    }
    // Biden
}
