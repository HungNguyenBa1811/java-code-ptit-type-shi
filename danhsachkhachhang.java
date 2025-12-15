import java.util.*;

class KH {
    private String id, name, sex, dob, addr, dob_sort;
    private static int i = 1;

    public KH(String name, String sex, String dob, String addr) {
        this.id = String.format("KH%03d", i++);
        this.name = chuanHoaName(name);
        this.sex = sex;
        this.dob = chuanHoaDob(new StringBuilder(dob));
        this.dob_sort = calcDob();
        this.addr = addr;
    }
    private String chuanHoaName(String name) {
        String[] w = name.trim().split("\\s+");
        String x = new String();
        for (int i = 0; i < w.length; i++) {
            x += w[i].substring(0, 1).toUpperCase() + w[i].substring(1).toLowerCase() + " ";
        }
        return x.trim();
    }
    private String chuanHoaDob(StringBuilder dob) {
        if (dob.charAt(1) == '/')
            dob.insert(0, '0');
        if (dob.charAt(4) == '/')
            dob.insert(3, '0');
        return dob.toString();
    }
    private String calcDob() {
        return String.format("%s/%s/%s", dob.substring(6, 10), dob.substring(3, 4), dob.substring(0, 1));
    }
    public String getDob_sort() {
        
        return dob_sort;
    }
    @Override
    public String toString() {
        return String.format("%s %s %s %s %s", id, name, sex, addr, dob);
    }
}

public class danhsachkhachhang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        KH[] a = new KH[n];
        for (int i = 0; i < n; i++) {
            a[i] = new KH(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine());
        }
        Arrays.sort(a, (KH o1, KH o2) -> {
            return o1.getDob_sort().compareTo(o2.getDob_sort());
        });
        for (int i = 0; i < n; i++)
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
