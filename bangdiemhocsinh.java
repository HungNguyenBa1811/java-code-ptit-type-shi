import java.util.*;

class BangDiem {
    private String id, name, xl;
    private double[] sc;
    private double avg;
    static int i = 1;
    public BangDiem(String name, double[] sc) {
        this.id = String.format("HS%02d", i++);
        this.name = name;
        this.sc = sc;
        this.avg = calcAvg();
        this.xl = toXl();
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
    public String getXl() {
        return xl;
    }
    public void setXl(String xl) {
        this.xl = xl;
    }
    public double[] getSc() {
        return sc;
    }
    public void setSc(double[] sc) {
        this.sc = sc;
    }
    public double getAvg() {
        return avg;
    }
    public void setAvg(double avg) {
        this.avg = avg;
    }
    public double calcAvg() {
        double sum = 0.0;
        for (int i = 0; i < 10; i++) {
            sum += sc[i];
        }
        long temp = Math.round(sum / 12 * 10);
        return (double) temp / 10;
    }
    public String toXl() {
        if (avg >= 9) return "XUAT SAC";
        if (avg >= 8) return "GIOI";
        if (avg >= 7) return "KHA";
        if (avg >= 5) return "TB";
        return "YEU";
    }
    @Override
    public String toString() {
        return String.format("%s %s %.1f %s", id, name, avg, xl);
    }
    
}

public class bangdiemhocsinh {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        BangDiem[] a = new BangDiem[n];
        for(int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new BangDiem(sc.nextLine(), new double[]{sc.nextDouble() * 2, sc.nextDouble() * 2, sc.nextDouble(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble()});
        }
        Arrays.sort(a, (BangDiem o1, BangDiem o2) -> {
            return -Double.compare(o1.getAvg(), o2.getAvg());
        });
        for(int i = 0; i < n; i++) System.out.println(a[i]);
        sc.close();
    } 
    // Biden
}