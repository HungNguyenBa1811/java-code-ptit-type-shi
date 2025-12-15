import java.util.*;

class ThiSinh {
    private String id, name, kv;
    private double d1, d2, d3;
    public ThiSinh(String id, String name, double d1, double d2, double d3) {
        this.id = id;
        this.name = name;
        this.kv = id.substring(0, 3);
        this.d1 = d1;
        this.d2 = d2;
        this.d3 = d3;
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getKv() {
        return kv;
    }
    public void setKv(String kv) {
        this.kv = kv;
    }
    public double getD1() {
        return d1;
    }
    public void setD1(double d1) {
        this.d1 = d1;
    }
    public double getD2() {
        return d2;
    }
    public void setD2(double d2) {
        this.d2 = d2;
    }
    public double getD3() {
        return d3;
    }
    public void setD3(double d3) {
        this.d3 = d3;
    }
    public double getExtraScore() {
        if(kv.equals("KV1")) 
            return 0.5;
        if(kv.equals("KV2")) 
            return 1.0;
        if(kv.equals("KV3")) 
            return 2.5;
        return 0;
    }
    public double getScore() {
        return d1 * 2 + d2 + d3 + getExtraScore();
    }
    public String huzano(double value) {
        String s = String.format("%.1f", value);
        if (s.endsWith(".0")) {
            return s.substring(0, s.length() - 2); 
        }
        return s;
    }
    @Override
    public String toString() {
        return String.format("%s %s %s %s ", id, name, huzano(getExtraScore()), huzano(getScore()));
    }
}

public class xacdinhdanhsachtrungtuyen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ThiSinh[] a = new ThiSinh[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new ThiSinh(sc.nextLine(), sc.nextLine(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
        }
        Arrays.sort(a, (ThiSinh o1, ThiSinh o2) -> {
            if (o1.getScore() == o2.getScore()) {
                return o1.getId().compareTo(o2.getId());
            }
            return -Double.compare(o1.getScore(), o2.getScore());
        });
        int res = sc.nextInt();
        System.out.println(a[res - 1].getScore());
        for (int i = 0; i < n; i++) 
            System.out.println(a[i] + ((a[i].getScore() >= a[res - 1].getScore()) ? "TRUNG TUYEN" : "TRUOT"));
        sc.close();
    }
    // Biden
}
