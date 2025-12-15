import java.util.*;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

class SP {
    private String ma, ten;
    private int gia, bh;
    public SP(String ma, String ten, int gia, int bh) {
        this.ma = ma;
        this.ten = ten;
        this.gia = gia;
        this.bh = bh;
    }
    public String getMa() {
        return ma;
    }
    public String getTen() {
        return ten;
    }
    public int getGia() {
        return gia;
    }
    public int getBh() {
        return bh;
    }
}

class KH {
    private String ma, ten, dchi, masp, ngaymua, ngayhethan, sortkey;
    private int sl, tong;
    private SP sp;
    private static int i = 1;
    public KH(String ten, String dchi, String masp, int sl, String ngaymua) {
        this.ma = String.format("KH%02d", i++);
        this.ten = ten;
        this.dchi = dchi;
        this.masp = masp;
        this.sl = sl;
        this.ngaymua = ngaymua;
    }
    public String getMa() {
        return ma;
    }
    public String getTen() {
        return ten;
    }
    public String getDchi() {
        return dchi;
    }
    public String getMasp() {
        return masp;
    }
    public int getSl() {
        return sl;
    }
    public String getNgaymua() {
        return ngaymua;
    }
    public SP getSp() {
        return sp;
    }
    public void setSp(SP sp) {
        this.sp = sp;
        this.ngayhethan = calcNgayhethan();
        this.tong = calcTong();
        this.sortkey = calcSortkey();
    }
    private String calcNgayhethan() {
        DateTimeFormatter fo = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate d = LocalDate.parse(ngaymua, fo);
        d = d.plusMonths(sp.getBh());
        return d.format(fo);
    }
    private String calcSortkey() {
        String[] w = ngayhethan.split("/");
        return String.format("%04d/%02d/%02d", Integer.parseInt(w[2]), Integer.parseInt(w[1]), Integer.parseInt(w[0]));
    }
    private int calcTong() {
        return sl * sp.getGia();
    }
    public String getSortkey() {
        return sortkey;
    }
    @Override
    public String toString() {
        return String.format("%s %s %s %s %d %s", ma, ten, dchi, masp, tong, ngayhethan);
    }
}

public class tinhngayhethanbaohanh {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("MUAHANG.in"));
        int n = sc.nextInt();
        Map<String, SP> mp = new HashMap<>();
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            SP x = new SP(sc.nextLine(), sc.nextLine(), sc.nextInt(), sc.nextInt());
            mp.put(x.getMa(), x);
        }
        int m = sc.nextInt();
        ArrayList<KH> b = new ArrayList<KH>();
        for (int i = 0; i < m; i++) {
            sc.nextLine();
            KH x = new KH(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextInt(), sc.next());
            x.setSp(mp.get(x.getMasp()));
            b.add(x);
        }
        Collections.sort(b, (o1, o2) -> {
            if(o1.getSortkey().equals(o2.getSortkey()))
                return o1.getMa().compareTo(o2.getMa());
            return o1.getSortkey().compareTo(o2.getSortkey());
        });
        for (KH x : b)
            System.out.println(x);
        sc.close();
    }
    // Biden
}
