import java.util.*;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

class KH {
    private String ma, ten, mph, nden, ndi;
    private int ngayluutru;
    private static int i = 1;
    public KH(String ten, String mph, String nden, String ndi) {
        this.ma = String.format("KH%02d", i++);
        this.ten = ten;
        this.mph = mph;
        this.nden = nden;
        this.ndi = ndi;
        this.ngayluutru = calcNgayluutru();
    }
    private int calcNgayluutru() {
        DateTimeFormatter fo = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate den = LocalDate.parse(nden, fo);
        LocalDate di = LocalDate.parse(ndi, fo);
        return (int) ChronoUnit.DAYS.between(den, di);
    }
    public int getNgayluutru() {
        return ngayluutru;
    }
    @Override
    public String toString() {
        return String.format("%s %s %s %d", ma, ten, mph, ngayluutru);
    }
    
}

public class danhsachluutru {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("KHACH.in"));
        int n = sc.nextInt();
        KH[] a = new KH[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new KH(sc.nextLine(), sc.next(), sc.next(), sc.next());
        }
        Arrays.sort(a, (KH o1, KH o2) -> -Integer.compare(o1.getNgayluutru(), o2.getNgayluutru()));
        for (int i = 0; i < n; i++) 
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
