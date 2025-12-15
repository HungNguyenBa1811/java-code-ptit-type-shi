import java.util.*;
import java.io.*;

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

public class sapxeptheomasinhvien {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        SV[] a = new SV[1005];
        int j = 0;
        while (sc.hasNextLine())
            a[j++] = new SV(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine());
        Arrays.sort(a, 0, j, (SV o1, SV o2) -> {
            return o1.getId().compareTo(o2.getId());
        });
        for (int i = 0; i < j; i++)
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
