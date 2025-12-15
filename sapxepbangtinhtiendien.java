import java.util.*;

class TienDien {
    private String id, loai; 
    private long cscu, csmoi, heso, ttien, phutroi, tong;
    private static int i = 1;
    public TienDien(String loai, long cscu, long csmoi) {
        this.id = String.format("KH%02d", i++);
        this.loai = loai;
        this.cscu = cscu;
        this.csmoi = csmoi;
        calcHeso();
        calcTtien();
        calcPhutroi();
        calcTong();
    }
    public long getTong() {
        return tong;
    }
    private void calcHeso() {
        if (loai.equals("KD")) this.heso = 3;
        if (loai.equals("NN")) this.heso = 5;
        if (loai.equals("TT")) this.heso = 4;
        if (loai.equals("CN")) this.heso = 2;
    }
    private void calcTtien() {
        this.ttien = (csmoi - cscu) * heso * 550;
    }
    private void calcPhutroi() {
        if (csmoi - cscu < 50) this.phutroi = 0;
        else if (csmoi - cscu > 100) this.phutroi = ttien;
        else this.phutroi = (long) Math.round(1.0 * ttien * 35 / 100);
    }
    private void calcTong() {
        this.tong = phutroi + ttien;
    } 
    @Override
    public String toString() {
        return id + " " + heso + " " + ttien + " " + phutroi + " " + tong;
    }
    
}

public class sapxepbangtinhtiendien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        TienDien[] a = new TienDien[n];
        for (int i = 0; i < n; i++) {
            a[i] = new TienDien(sc.next(), sc.nextLong(), sc.nextLong());
        }
        Arrays.sort(a, (TienDien o1, TienDien o2) -> {
            return -Long.compare(o1.getTong(), o2.getTong());
        });
        for (int i = 0; i < n; i++) {
            System.out.println(a[i]);
        }
        sc.close();
    }
    // Biden
}
