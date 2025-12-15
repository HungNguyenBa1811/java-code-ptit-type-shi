import java.util.*;

public class danhsachdoituongsinhvien3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        SinhVien[] a = new SinhVien[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new SinhVien(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextDouble());
        }
        Arrays.sort(a, (SinhVien o1, SinhVien o2) -> -Double.compare(o1.getGpa(), o2.getGpa()));
        for (int i = 0; i < n; i++)
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}

class SinhVien {
    private String id, name, classroom, dob;
    private double gpa;
    static int i = 1;
    public SinhVien(String name, String classroom, String dob, double gpa) {
        this.id = "B20DCCN" + String.format("%03d", i); i++;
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

    public void chuanhoaten() {
        String s = new String();
        String[] w = name.trim().split("\\s+");
        for (int i = 0; i < w.length; i++) {
            s += w[i].substring(0, 1).toUpperCase() + w[i].substring(1).toLowerCase() + " ";
        }
        name = s.trim();
    }

    @Override
    public String toString() {
        chuanhoa();
        chuanhoaten();
        return String.format("%s %s %s %s %.2f", id, name, classroom, dob, gpa);
    }
}