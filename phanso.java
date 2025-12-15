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

    @Override
    public String toString() {
        rutgon();
        return tu + "/" + mau;
    }
}

public class phanso {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PS a = new PS(sc.nextLong(), sc.nextLong());
        System.out.print(a);
        sc.close();
    }
    // Biden
}
