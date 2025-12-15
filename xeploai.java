import java.util.*;
import java.io.*;

class XL {
    private String ma, ten, xl;
    private double dlt, dth, dt, tb;
    private static int i = 1;
    public XL(String ten, double dlt, double dth, double dt) {
        this.ma = String.format("SV%02d", i++);
        this.ten = sunsun50(ten);
        this.dlt = dlt;
        this.dth = dth;
        this.dt = dt;
        this.tb = calcTb();
        this.xl = calcXl();
    }
    private double calcTb(){
        return dlt * 0.25 + dth * 0.35 + dt * 0.4; 
    }
    private String calcXl(){
        if(tb >= 8) return "GIOI";
        if(tb >= 6.5) return "KHA";
        if(tb >= 5) return "TRUNG BINH";
        return "KEM";
    }
    private String sunsun50(String name) {
        String res = new String();
        String[] w = name.trim().toLowerCase().split("\\s+");
        for (int i = 0; i < w.length; i++) {
            res += w[i].substring(0, 1).toUpperCase() + w[i].substring(1) + " ";
        }
        return res.trim();
    }
    public double getTb() {
        return tb;
    }
    @Override
    public String toString() {
        return String.format("%s %s %.2f %s", ma, ten, tb, xl);
    }
    
}

public class xeploai {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("BANGDIEM.in"));
        int n = sc.nextInt();
        XL[] a = new XL[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new XL(sc.nextLine(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
        }
        Arrays.sort(a, (XL o1, XL o2) -> -Double.compare(o1.getTb(), o2.getTb()));
        for (int i = 0; i < n; i++)
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
