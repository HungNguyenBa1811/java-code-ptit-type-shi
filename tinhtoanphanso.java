import java.util.*;

class PS {
    private long tu;
    private long mau;

    public PS() {
    }

    public PS(long tu, long mau) {
        this.tu = tu;
        this.mau = mau;
    }

    public long getTu() {
        return tu;
    }

    public void setTu(long tu) {
        this.tu = tu;
    }

    public long getMau() {
        return mau;
    }

    public void setMau(long mau) {
        this.mau = mau;
    }

    public long gcd(long a, long b) {
        if (b == 0)
            return a;
        return gcd(b, a % b);
    }

    public void rutgon() {
        long g = gcd(tu, mau);
        tu /= g;
        mau /= g;
    }

    public PS cong(PS o) {
        PS res = new PS();
        res.setTu(tu * o.getMau() + o.getTu() * mau);
        res.setMau(mau * o.getMau());
        res.rutgon();
        return res;
    }

    public PS nhan(PS o) {
        PS res = new PS();
        res.setTu(tu * o.getTu());
        res.setMau(mau * o.getMau());
        res.rutgon();
        return res;
    }

    @Override
    public String toString() {
        rutgon();
        return tu + "/" + mau;
    }
}

public class tinhtoanphanso {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            PS a = new PS(sc.nextLong(), sc.nextLong());
            PS b = new PS(sc.nextLong(), sc.nextLong());
            PS c = (a.cong(b)).nhan(a.cong(b));
            PS d = a.nhan(b).nhan(c);
            System.out.println(c + " " + d);
        }
        sc.close();
    }
    // Biden
}
