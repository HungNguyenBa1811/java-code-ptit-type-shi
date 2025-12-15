import java.util.*;
import java.io.*;

class MH {
    private String id, name;
    private int credit;
    public MH(String id, String name, int credit) {
        this.id = id;
        this.name = name;
        this.credit = credit;
    }
    public String getName() {
        return name;
    }
    @Override
    public String toString() {
        return String.format("%s %s %d", id, name, credit);
    }
    
}

public class danhsachmonhoc {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("MONHOC.in"));
        int n = sc.nextInt();
        MH[] a = new MH[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new MH(sc.nextLine(), sc.nextLine(), sc.nextInt());
        }
        Arrays.sort(a, (MH o1, MH o2) -> o1.getName().compareTo(o2.getName()));
        for (int i = 0; i < n; i++)
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
