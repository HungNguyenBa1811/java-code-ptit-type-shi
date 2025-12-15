import java.util.*;

class NV {
    private String id, name, sex, dob, addr, $id, $date;
    static int i = 1;
    public NV(String name, String sex, String dob, String addr, String $id, String $date) {
        this.id = String.format("%05d", i++);
        this.name = name;
        this.sex = sex;
        this.dob = dob;
        this.addr = addr;
        this.$id = $id;
        this.$date = $date;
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
    public String getSex() {
        return sex;
    }
    public void setSex(String sex) {
        this.sex = sex;
    }
    public String getDob() {
        return dob;
    }
    public void setDob(String dob) {
        this.dob = dob;
    }
    public String getAddr() {
        return addr;
    }
    public void setAddr(String addr) {
        this.addr = addr;
    }
    public String get$id() {
        return $id;
    }
    public void set$id(String $id) {
        this.$id = $id;
    }
    public String get$date() {
        return $date;
    }
    public void set$date(String $date) {
        this.$date = $date;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %s %s %s %s", id, name, sex, dob, addr, $id, $date);
    }
}


public class danhsachdoituongnhanvien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        NV[] a = new NV[n];
        for (int i = 0; i < n; i++) {
            a[i] = new NV(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine());
        }
        for (int i = 0; i < n; i++) {
            System.out.println(a[i]);
        }
        sc.close();
    }
    // Biden
}