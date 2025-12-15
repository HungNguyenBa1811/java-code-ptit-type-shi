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

    public PS add(PS x) {
        PS tmp = new PS(0, 1);
        tmp.setTu(this.tu * x.getMau() + this.mau * x.getTu());
        tmp.setMau(this.mau * x.getMau());
        tmp.rutgon();
        return tmp;
    }

    public void rutgon() {
        long g = gcd(tu, mau);
        tu /= g;
        mau /= g;
    }

    @Override
    public String toString() {
        return tu + "/" + mau;
    }
}

public class tongphanso {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PS p = new PS(sc.nextLong(), sc.nextLong());
        PS q = new PS(sc.nextLong(), sc.nextLong());
        System.out.print(p.add(q));
        sc.close();
    }
    // Biden
}