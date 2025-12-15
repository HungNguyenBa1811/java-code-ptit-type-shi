import java.util.*;

class TS {
    private String name, dob;
    private double d1, d2, d3;
    public TS(String name, String dob, double d1, double d2, double d3) {
        this.name = name;
        this.dob = dob;
        this.d1 = d1;
        this.d2 = d2;
        this.d3 = d3;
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
    public double total() {
        return d1 + d2 + d3;
    }

    @Override
    public String toString() {
        return String.format("%s %s %.1f", name, dob, total());
    }
}

public class khaibaolopthisinh {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TS a = new TS(sc.nextLine(), sc.nextLine(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
        System.out.print(a);
        sc.close();
    }
    // Biden
}
