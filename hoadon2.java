import java.util.*;
import java.io.*;

class KH {
    private String _id, name, sex, dob, addr;

    public KH(String _id, String name, String sex, String dob, String addr) {
        this._id = _id;
        this.name = name;
        this.sex = sex;
        this.dob = dob;
        this.addr = addr;
    }

    public String get_id() {
        return _id;
    }

    public void set_id(String _id) {
        this._id = _id;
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

    @Override
    public String toString() {
        return String.format("%s %s ", name, addr);
    }
}

class MH {
    private String _id, name, unit;
    private long buy, sell;

    public MH(String _id, String name, String unit, long buy, long sell) {
        this._id = _id;
        this.name = name;
        this.unit = unit;
        this.buy = buy;
        this.sell = sell;
    }

    public String get_id() {
        return _id;
    }

    public void set_id(String _id) {
        this._id = _id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public long getBuy() {
        return buy;
    }

    public void setBuy(long buy) {
        this.buy = buy;
    }

    public long getSell() {
        return sell;
    }

    public void setSell(long sell) {
        this.sell = sell;
    }

    @Override
    public String toString() {
        return String.format("%s %s %d %d ", name, unit, buy, sell);
    }
}

class HD {
    private String _id, mh_id, kh_id;
    private long sl;

    public HD(String _id, String kh_id, String mh_id, long sl) {
        this._id = _id;
        this.mh_id = mh_id;
        this.kh_id = kh_id;
        this.sl = sl;
    }

    public String get_id() {
        return _id;
    }

    public void set_id(String _id) {
        this._id = _id;
    }

    public String getMh_id() {
        return mh_id;
    }

    public void setMh_id(String mh_id) {
        this.mh_id = mh_id;
    }

    public String getKh_id() {
        return kh_id;
    }

    public void setKh_id(String kh_id) {
        this.kh_id = kh_id;
    }

    public long getSl() {
        return sl;
    }

    public void setSl(long sl) {
        this.sl = sl;
    }
}

public class hoadon2 {
    public static String createName(int x, String s) {
        if (x < 10)
            return s + "00" + x;
        if (x < 100)
            return s + "0" + x;
        return s + x;
    }

    public static void main(String[] args) throws IOException {
        File _KH = new File("KH.in");
        File _MH = new File("MH.in");
        File _HD = new File("HD.in");
        Scanner sc1, sc2, sc3;

        KH[] a_kh = new KH[21];
        MH[] a_mh = new MH[41];
        HD[] a_hd = new HD[101];

        sc1 = new Scanner(_KH);
        sc2 = new Scanner(_MH);
        sc3 = new Scanner(_HD);
        Map<String, KH> id_to_kh = new HashMap<>();
        Map<String, MH> id_to_mh = new HashMap<>();
        int n;

        n = sc1.nextInt();
        sc1.nextLine();
        for (int i = 0; i < n; i++) {
            String tmp = createName(i + 1, "KH");
            a_kh[i] = new KH(tmp, sc1.nextLine(), sc1.nextLine(), sc1.nextLine(), sc1.nextLine());
            id_to_kh.put(tmp, a_kh[i]);
        }
        n = sc2.nextInt();
        for (int i = 0; i < n; i++) {
            sc2.nextLine();
            String tmp = createName(i + 1, "MH");
            String name = sc2.nextLine();
            String unit = sc2.nextLine();
            long buy = sc2.nextLong();
            long sell = sc2.nextLong();
            a_mh[i] = new MH(tmp, name, unit, buy, sell);
            id_to_mh.put(tmp, a_mh[i]);
        }
        n = sc3.nextInt();
        for (int i = 0; i < n; i++) {
            String tmp = createName(i + 1, "HD");
            a_hd[i] = new HD(tmp, sc3.next(), sc3.next(), sc3.nextLong());
        }

        for (int i = 0; i < n; i++) {
            HD a = a_hd[i];
            KH ans_kh = id_to_kh.get(a.getKh_id());
            MH ans_mh = id_to_mh.get(a.getMh_id());
            long $$$ = ans_mh.getSell() * a.getSl();
            System.out.println(a.get_id() + " " + ans_kh + ans_mh + a.getSl() + " " + $$$);
        }

        sc1.close();
        sc2.close();
        sc3.close();
    }
    // Biden
}
