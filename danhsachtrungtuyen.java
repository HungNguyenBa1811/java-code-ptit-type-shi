import java.util.*;
import java.io.*;

class ThiSinh {
    private String id, name, kv;
    private double d1, d2, d3, dut, dxt;
    public ThiSinh(String id, String name, double d1, double d2, double d3) {
        this.id = id;
        this.name = sunsun50(name);
        this.kv = id.substring(0, 3);
        this.d1 = d1;
        this.d2 = d2;
        this.d3 = d3;
        this.dut = getExtraScore();
        this.dxt = getScore();
    }
    private double getExtraScore() {
        if(kv.equals("KV1")) 
            return 0.5;
        if(kv.equals("KV2")) 
            return 1.0;
        if(kv.equals("KV3")) 
            return 2.5;
        return 0;
    }
    private double getScore() {
        return d1 * 2 + d2 + d3 + getExtraScore();
    }
    private String huzano(double value) {
        String s = String.format("%.1f", value);
        if (s.endsWith(".0")) {
            return s.substring(0, s.length() - 2); 
        }
        return s;
    }
    private String sunsun50(String name) {
        String res = new String();
        String[] w = name.trim().toLowerCase().split("\\s+");
        for (int i = 0; i < w.length; i++) {
            res += w[i].substring(0, 1).toUpperCase() + w[i].substring(1) + " ";
        }
        return res.trim();
    }
    public String getId() {
        return id;
    }
    public double getDxt() {
        return dxt;
    }
    @Override
    public String toString() {
        return String.format("%s %s %s %s ", id, name, huzano(dut), huzano(dxt));
    }
}


public class danhsachtrungtuyen {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("THISINH.in"));
        int n = sc.nextInt();
        ThiSinh[] a = new ThiSinh[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new ThiSinh(sc.nextLine(), sc.nextLine(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
        }
        Arrays.sort(a, (ThiSinh o1, ThiSinh o2) -> {
            if (o1.getDxt() == o2.getDxt()) {
                return o1.getId().compareTo(o2.getId());
            }
            return -Double.compare(o1.getDxt(), o2.getDxt());
        });
        int res = sc.nextInt();
        System.out.println(a[res - 1].getDxt());
        for (int i = 0; i < n; i++) 
            System.out.println(a[i] + ((a[i].getDxt() >= a[res - 1].getDxt()) ? "TRUNG TUYEN" : "TRUOT"));
        sc.close();
    }
    // Biden    
}
