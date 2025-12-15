import java.util.*;

class SV {
    private String id, name, classroom, dob;
    private double gpa;
    public SV(String id, String name, String classroom, String dob, double gpa) {
        this.id = id;
        this.name = name;
        this.classroom = classroom;
        this.dob = dob;
        this.gpa = gpa;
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
    public String getDob() {
        return dob;
    }
    public void setDob(String dob) {
        this.dob = dob;
    }
    public double getGpa() {
        return gpa;
    }
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public void chuanhoa() {
        StringBuilder x = new StringBuilder(dob);
        if (x.charAt(1) == '/')
            x.insert(0, '0');
        if (x.charAt(4) == '/')
            x.insert(3, '0');
        dob = x.toString();
    }

    @Override
    public String toString() {
        chuanhoa();
        return String.format("%s %s %s %s %.2f", id, name, classroom, dob, gpa);
    }
}

public class khaibaolopsinhvien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SV a = new SV("B20DCCN001", sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextDouble());
        System.out.println(a);
        sc.close();
    }
    // Biden
}