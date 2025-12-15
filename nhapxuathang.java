import java.util.*;

class HangHoa {
    private String ma, ten, loai;
    private long lai, nhap, slnhap, slxuat, totalnhap, totalxuat;
    public HangHoa(String ma, String ten, String loai) {
        this.ma = ma;
        this.ten = ten;
        this.loai = loai;
        this.lai = calcLai();
    }
    private long calcLai() {
        if(loai.equals("A")) return 8;
        if(loai.equals("B")) return 5;
        return 2;
    }
    public String getMa() {
        return ma;
    }
    public void setNhap(long nhap) {
        this.nhap = nhap;
    }
    public void setSlnhap(long slnhap) {
        this.slnhap = slnhap;
    }
    public void setSlxuat(long slxuat) {
        this.slxuat = slxuat;
        resolver();
    }
    private void resolver() {
        this.totalnhap = nhap * slnhap;
        this.totalxuat = (long) Math.round(nhap * slxuat * (100 + lai) / 1000) * 10;
    }
    @Override
    public String toString() {
        return ma + " " + ten + " " + totalnhap + " " + totalxuat;
    }
}

public class nhapxuathang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        HangHoa[] a = new HangHoa[n];
        for (int i = 0; i < n; i++) {
            a[i] = new HangHoa(sc.nextLine(), sc.nextLine(), sc.nextLine());
        }
        int q = sc.nextInt();
        while (q-- > 0) {
            String id = sc.next();
            long slnhap = sc.nextLong();
            long nhap = sc.nextLong();
            long slxuat = sc.nextLong();
            for (int i = 0; i < n; i++) {
                if (id.equals(a[i].getMa())) {
                    a[i].setSlnhap(slnhap);
                    a[i].setNhap(nhap);
                    a[i].setSlxuat(slxuat);
                    System.out.println(a[i]);
                    break;
                }
            }
        }
        sc.close();
    }
    // Biden
}
