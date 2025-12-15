import java.util.*;

class GV {
    String id, name;
    long lcb;
    public GV(String id, String name, long lcb) {
        this.id = id;
        this.name = name;
        this.lcb = lcb;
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
    public long getLcb() {
        return lcb;
    }
    public void setLcb(long lcb) {
        this.lcb = lcb;
    }
    public long getMul() {
        String res = id.substring(2, 4);
        return (res.charAt(0) - '0') * 10 + (res.charAt(1) - '0');
    }
    public long getExt() {
        String res = id.substring(0, 2);
        if (res.equals("HT")) return 2000000;
        if (res.equals("HP")) return 900000;
        return 500000;
    }

    @Override
    public String toString() {
        long mul = getMul();
        long ext = getExt();
        return String.format("%s %s %d %d %d", id, name, mul, ext, lcb * mul + ext);
    }
}

public class tinhthunhapgiaovien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GV a = new GV(sc.nextLine(), sc.nextLine(), sc.nextLong());
        System.out.print(a);
        sc.close();
    }
    // Biden
}