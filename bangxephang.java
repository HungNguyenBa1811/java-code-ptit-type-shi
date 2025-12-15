import java.util.*;

class BXH {
    private String name;
    private int submit, all;
    public BXH(String name, int submit, int all) {
        this.name = name;
        this.submit = submit;
        this.all = all;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getSubmit() {
        return submit;
    }
    public void setSubmit(int submit) {
        this.submit = submit;
    }
    public int getAll() {
        return all;
    }
    public void setAll(int all) {
        this.all = all;
    }
    @Override
    public String toString() {
        return String.format("%s %d %d", name, submit, all);
    }
    
}

public class bangxephang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        BXH[] a = new BXH[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new BXH(sc.nextLine(), sc.nextInt(), sc.nextInt());
        }
        Arrays.sort(a, (BXH o1, BXH o2) -> {
            if(o1.getSubmit() == o2.getSubmit()){
                if(o1.getAll() == o2.getAll())
                    return o1.getName().toLowerCase().compareTo(o2.getName().toLowerCase());
                return Integer.compare(o1.getAll(), o2.getAll());
            }
            return -Integer.compare(o1.getSubmit(), o2.getSubmit());
        });
        for (int i = 0; i < n; i++)
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
