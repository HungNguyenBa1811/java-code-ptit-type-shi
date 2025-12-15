import java.util.*;

class SV {
    private String id, name, classroom, mail;
    public SV(String id, String name, String classroom, String mail) {
        this.id = id;
        this.name = name;
        this.classroom = classroom;
        this.mail = mail;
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
    public String getMail() {
        return mail;
    }
    public void setMail(String mail) {
        this.mail = mail;
    }
    @Override
    public String toString() {
        return String.format("%s %s %s %s", id, name, classroom, mail);
    }
    
}

public class lietkesinhvientheonganh {
    public static String facultyToCode(String s) {
        if (s.equals("ke toan")) return "DCKT";
        if (s.equals("cong nghe thong tin")) return "DCCN";
        if (s.equals("an toan thong tin")) return "DCAT";
        if (s.equals("vien thong")) return "DCVT";
        if (s.equals("dien tu")) return "DCDT";
        return "";
    }
    public static boolean check (String s, SV x) {
        if(facultyToCode(s.toLowerCase()).equals("DCCN") || facultyToCode(s.toLowerCase()).equals("DCAT"))
            return !x.getClassroom().startsWith("E");
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        SV[] a = new SV[n];
        for (int i = 0; i < n; i++)
            a[i] = new SV(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine());
        
        int q = sc.nextInt();
        sc.nextLine();
        while(q-- > 0) {
            String s = sc.nextLine();
            System.out.println("DANH SACH SINH VIEN NGANH " + s.toUpperCase() + ":");
            for (int i = 0; i < n; i++) {
                if (check(s, a[i]) && a[i].getId().substring(3,7).equals(facultyToCode(s.toLowerCase()))) {
                    System.out.println(a[i]);
                }
            }
        }
        sc.close();
    }
    // Biden
}
