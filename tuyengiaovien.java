import java.util.*;

class GV {
    private String ma, ten, maut, mon, xl;
    private double th, cm, uutien, tong;
    private static int i = 1;
    public GV(String ten, String maut, double th, double cm) {
        this.ma = String.format("GV%02d", i++);
        this.ten = ten;
        this.maut = maut;
        this.mon = calcMon();
        this.uutien = calcUutien();
        this.th = th;
        this.cm = cm;
        this.tong = calcTong();
        this.xl = calcXl();
    }
    private String calcMon() {
        String res = maut.substring(0, 1);
        if (res.equals("A")) return "TOAN";
        if (res.equals("B")) return "LY";
        return "HOA";
    }
    private double calcUutien() {
        String res = maut.substring(1);
        if (res.equals("1")) return 2.0;
        if (res.equals("2")) return 1.5;
        if (res.equals("3")) return 1.0;
        return 0;
    }
    private double calcTong() {
        return th * 2 + cm + uutien;
    }
    private String calcXl() {
        if(tong >= 18) return "TRUNG TUYEN";
        return "LOAI";
    }
    public double getTong() {
        return tong;
    }
    @Override
    public String toString() {
        return String.format("%s %s %s %.1f %s", ma, ten, mon, tong, xl);
    }
    
}

public class tuyengiaovien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        GV[] a = new GV[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new GV(sc.nextLine(), sc.next(), sc.nextDouble(), sc.nextDouble());
        }
        Arrays.sort(a, (GV o1, GV o2) -> {
            return -Double.compare(o1.getTong(), o2.getTong());
        });
        for (int i = 0; i < n; i++)
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
