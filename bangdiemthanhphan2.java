import java.util.*;

class TS {
    private String id, name, classroom;
    private double d1, d2, d3;
    public TS(String id, String name, String classroom, double d1, double d2, double d3) {
        this.id = id;
        this.name = name;
        this.classroom = classroom;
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
    public String getClassroom() {
        return classroom;
    }
    public void setClassroom(String classroom) {
        this.classroom = classroom;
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
    @Override
    public String toString() {
        return String.format("%s %s %s %.1f %.1f %.1f", id, name, classroom, d1, d2, d3);
    }
}

public class bangdiemthanhphan2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        TS[] a = new TS[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new TS(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
        }
        Arrays.sort(a, (TS o1, TS o2) -> {
            return o1.getName().toLowerCase().compareTo(o2.getName().toLowerCase());
        });
        for (int i = 0; i < n; i++)
            System.out.println((i + 1) + " " + a[i]);
        sc.close();
    }
    // Biden
}

