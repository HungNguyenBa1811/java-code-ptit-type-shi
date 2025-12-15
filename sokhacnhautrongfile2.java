import java.io.*;

public class sokhacnhautrongfile2 {
    public static void main(String[] args) {
        try {
            DataInputStream sc = new DataInputStream(new FileInputStream("DATA.IN"));
            int[] mp = new int[1001];
            for (int i = 0; i < 100000; i++) {
                mp[sc.readInt()]++;
            }
            for (int i = 0; i < 1001; i++) {
                if (mp[i] > 0) {
                    System.out.println(i + " " + mp[i]);
                }
            }
            sc.close();
        } catch (IOException e) {
        }
    }
    // Biden
}