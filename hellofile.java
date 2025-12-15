import java.util.*;
import java.io.*;

public class hellofile {
    public static void main(String[] args) throws IOException {
        File hello = new File("Hello.txt");
        Scanner sc = new Scanner(hello);
        while(sc.hasNextLine()) {
            System.out.println(sc.nextLine());
        }
        sc.close();
    }
    // Biden
}