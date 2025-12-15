import java.util.*;

class DN {
    private String id, name;
    private int tt;
    public DN(String id, String name, int tt) {
        this.id = id;
        this.name = name;
        this.tt = tt;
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
    public int getTt() {
        return tt;
    }
    public void setTt(int tt) {
        this.tt = tt;
    }
    @Override
    public String toString() {
        return String.format("%s %s %d", id, name, tt);
    }
}

public class danhsachdoanhnghiepnhansinhvienthuctap2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        DN[] a = new DN[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new DN(sc.nextLine(), sc.nextLine(), sc.nextInt());
        }
        Arrays.sort(a, (DN o1, DN o2) -> {
            if(o1.getTt() == o2.getTt())
                return o1.getId().compareTo(o2.getId());
            return -Integer.compare(o1.getTt(), o2.getTt());
        });
        int q = sc.nextInt();
        while(q-- > 0) {
            int l = sc.nextInt();
            int r = sc.nextInt();
            System.out.println("DANH SACH DOANH NGHIEP NHAN TU " + l + " DEN " + r + " SINH VIEN:");
            for (int i = 0; i < n; i++) {
                if (a[i].getTt() >= l && a[i].getTt() <= r) {
                    System.out.println(a[i]);
                }
            }
        }   
        sc.close();
    }
    // Biden
}
