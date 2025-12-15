import java.util.*;

class NV {
    private String id, name, sex, dob, addr, $id, $date;
    private int d, m, y;
    static int i = 1;
    public NV(String name, String sex, String dob, String addr, String $id, String $date) {
        this.id = String.format("%05d", i++);
        this.name = name;
        this.sex = sex;
        this.dob = dob;
        this.addr = addr;
        this.$id = $id;
        this.$date = $date;
        this.d = Integer.parseInt(dob.substring(0, 2));
        this.m = Integer.parseInt(dob.substring(3, 5));
        this.y = Integer.parseInt(dob.substring(6, 10));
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
    public int getD() {
        return d;
    }
    public void setD(int d) {
        this.d = d;
    }
    public int getM() {
        return m;
    }
    public void setM(int m) {
        this.m = m;
    }
    public int getY() {
        return y;
    }
    public void setY(int y) {
        this.y = y;
    }
    @Override
    public String toString() {
        return String.format("%s %s %s %s %s %s %s", id, name, sex, dob, addr, $id, $date);
    }
}


public class sapxepdanhsachdoituongnhanvien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        NV[] a = new NV[n];
        for (int i = 0; i < n; i++) {
            a[i] = new NV(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine());
        }
        Arrays.sort(a, (NV o1, NV o2) -> {
            if (o1.getY() == o2.getY()) {
                if (o1.getM() == o2.getM()) {
                    return Integer.compare(o1.getD(), o2.getD());
                }
                return Integer.compare(o1.getM(), o2.getM());
            }
            return Integer.compare(o1.getY(), o2.getY());
        });
        for (int i = 0; i < n; i++) {
            System.out.println(a[i]);
        }
        sc.close();
    }
    // Biden
}
