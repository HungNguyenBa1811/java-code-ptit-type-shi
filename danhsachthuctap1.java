import java.util.*;

class TT {
    private int stt;
    private String id, name, classroom, email, company;
    static int i = 1;
    public TT(String id, String name, String classroom, String email, String company) {
        this.stt = i++;
        this.id = id;
        this.name = name;
        this.classroom = classroom;
        this.email = email;
        this.company = company;
    }
    public int getStt() {
        return stt;
    }
    public void setStt(int stt) {
        this.stt = stt;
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
    public String getClassroom() {
        return classroom;
    }
    public void setClassroom(String classroom) {
        this.classroom = classroom;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getCompany() {
        return company;
    }
    public void setCompany(String company) {
        this.company = company;
    }
    @Override
    public String toString() {
        return String.format("%d %s %s %s %s %s", stt, id, name, classroom, email, company);
    }
}

public class danhsachthuctap1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        TT[] a = new TT[n];
        for (int i = 0; i < n; i++)
            a[i] = new TT(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine());
        Arrays.sort(a, (TT o1, TT o2) -> {
            return o1.getName().toLowerCase().compareTo(o2.getName().toLowerCase());
        });
        int q = sc.nextInt();
        sc.nextLine();
        while (q-- > 0) {
            String s = sc.nextLine();
            for (int i = 0; i < n; i++) {
                if (a[i].getCompany().equals(s)) {
                    System.out.println(a[i]);
                }
            }
        }
        sc.close();
    }
    // Biden
}
