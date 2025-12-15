import java.util.*;

class SV {
    private String id, name, classroom, note;
    private int cc;
    public SV(String id, String name, String classroom) {
        this.id = id;
        this.name = name;
        this.classroom = classroom;
    }
    public String getId() {
        return id;
    }
    public String getClassroom() {
        return classroom;
    }
    public void setNote(String note) {
        this.note = note;
    }
    public void setCc(int cc) {
        this.cc = cc;
    }
    @Override
    public String toString() {
        return id + " " + name + " " + classroom + " " + cc + " " + note;
    }
    
}

public class diemdanh2 {
    public static void solve(SV a, String s) {
        int tmp = 10;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'v') tmp -= 2;
            else if (s.charAt(i) == 'm') tmp -= 1;
        }
        if (tmp <= 0) {
            a.setCc(0);
            a.setNote("KDDK");
        } else {
            a.setCc(tmp);
            a.setNote(new String());
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        SV[] a = new SV[n];
        Map<String, SV> mp = new HashMap<>();
        for (int i = 0; i < n; i++) {
            a[i] = new SV(sc.nextLine(), sc.nextLine(), sc.nextLine());
            mp.put(a[i].getId(), a[i]);
        }
        for (int i = 0; i < n; i++) {
            solve(mp.get(sc.next()), sc.next());
        }
        String clr = sc.next();
        for (int i = 0; i < n; i++) {
            if (a[i].getClassroom().equals(clr))
                System.out.println(a[i]);
        }
        sc.close();
    }
    // Biden
}