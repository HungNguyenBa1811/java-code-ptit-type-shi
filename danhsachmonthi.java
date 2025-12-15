import java.util.*;
import java.io.*;

class MT {
    private String id, name, desc;
    public MT(String id, String name, String desc) {
        this.id = id;
        this.name = name;
        this.desc = desc;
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
    public String getDesc() {
        return desc;
    }
    public void setDesc(String desc) {
        this.desc = desc;
    }
    @Override
    public String toString() {
        return String.format("%s %s %s", id, name, desc);
    }
}

public class danhsachmonthi {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("MONHOC.in"));
        int n = sc.nextInt();
        sc.nextLine();
        MT[] a = new MT[n];
        for (int i = 0; i < n; i++) 
            a[i] = new MT(sc.nextLine(), sc.nextLine(), sc.nextLine());
        Arrays.sort(a, (MT o1, MT o2) -> o1.getId().compareTo(o2.getId()));
        for (MT x : a) {
            System.out.println(x);
        }
        sc.close();
    }
    // Biden
}
