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

public class lietkesinhvientheokhoa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        SV[] a = new SV[n];
        for (int i = 0; i < n; i++)
            a[i] = new SV(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine());
        
        int q = sc.nextInt();
        while(q-- > 0) {
            String s = sc.next();
            System.out.println("DANH SACH SINH VIEN KHOA " + s + ":");
            for (int i = 0; i < n; i++) {
                if (a[i].getClassroom().substring(1,3).equals(s.substring(2,4))) {
                    System.out.println(a[i]);
                }
            }
        }
        sc.close();
    }
    // Biden
}
