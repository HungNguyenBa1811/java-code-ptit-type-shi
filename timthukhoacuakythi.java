import java.util.*;

class TS {
    private String name, dob;
    private double d1, d2, d3, dall;
    private int id;
    static int i = 1;
    public TS(String name, String dob, double d1, double d2, double d3) {
        this.id = i++;
        this.name = name;
        this.dob = dob;
        this.d1 = d1;
        this.d2 = d2;
        this.d3 = d3;
        this.dall = d1 + d2 + d3;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDob() {
        return dob;
    }
    public void setDob(String dob) {
        this.dob = dob;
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
    public double getDall() {
        return dall;
    }
    public void setDall(double dall) {
        this.dall = dall;
    }

    @Override
    public String toString() {
        return String.format("%d %s %s %.1f", id, name, dob, dall);
    }
}

public class timthukhoacuakythi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        TS[] a = new TS[n];
        for(int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new TS(sc.nextLine(), sc.nextLine(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
        }
        Arrays.sort(a, (TS o1, TS o2) -> {
            if (o1.getDall() == o2.getDall())
                return Integer.compare(o1.getId(), o2.getId());
            return Double.compare(o1.getDall(), o2.getDall());
        });
        double jmax = -1;
        for(int i = 0; i < n; i++) {
            jmax = Math.max(jmax, a[i].getDall());
        }
        for(int i = 0; i < n; i++) {
            if(a[i].getDall() == jmax) {
                System.out.println(a[i]);
            }
        }
        sc.close();
    }
    // Biden
}