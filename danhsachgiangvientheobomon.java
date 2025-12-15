import java.util.*;

class GV {
    private String id, name, subject, subjectId, fname;
    static int i = 1;
    public GV(String name, String subject) {
        this.id = String.format("GV%02d", i++);
        this.name = name;
        this.subject = subject;
        this.subjectId = convertToID();
        this.fname = convertToFname();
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
    public String getSubject() {
        return subject;
    }
    public void setSubject(String subject) {
        this.subject = subject;
    }
    public String getSubjectId() {
        return subjectId;
    }
    public void setSubjectId(String subjectId) {
        this.subjectId = subjectId;
    }
    public String getFname() {
        return fname;
    }
    public void setFname(String fname) {
        this.fname = fname;
    }
    public String convertToFname() {
        String[] w = name.split("\\s+");
        return w[w.length - 1].toLowerCase();
    }
    public String convertToID() {
        String[] w = subject.split("\\s+");
        String res = new String();
        for (int i = 0; i < w.length; i++) {
            res += w[i].toUpperCase().charAt(0);
        }
        return res;
    }
    @Override
    public String toString() {
        return String.format("%s %s %s", id, name, subjectId);
    }
}

public class danhsachgiangvientheobomon {
    public static String convertToID(String s) {
        String[] w = s.split("\\s+");
        String res = new String();
        for (int i = 0; i < w.length; i++) {
            res += w[i].toUpperCase().charAt(0);
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        GV[] a = new GV[n];
        for (int i = 0; i < n; i++)
            a[i] = new GV(sc.nextLine(), sc.nextLine());
        
        int q = sc.nextInt();
        sc.nextLine();
        while(q-- > 0) {
            String s = sc.nextLine();
            System.out.println("DANH SACH GIANG VIEN BO MON " + convertToID(s) + ":");
            for (int i = 0; i < n; i++) {
                if (a[i].getSubject().toLowerCase().equals(s.toLowerCase())) {
                    System.out.println(a[i]);
                }
            }
        }
        sc.close();
    }
    // Biden
}