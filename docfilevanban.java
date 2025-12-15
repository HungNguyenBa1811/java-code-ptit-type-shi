import java.util.*;
import java.io.*;

public class docfilevanban {
    public static void main(String[] args) throws IOException {
        File f = new File("DATA.in");
        Scanner sc = new Scanner(f);
        while (sc.hasNextLine()) {
            System.out.println(sc.nextLine());
        }
        sc.close();
    }
    // Biden
}
