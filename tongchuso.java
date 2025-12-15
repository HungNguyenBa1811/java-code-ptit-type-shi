import java.util.*;
import java.io.*;

public class tongchuso {
    public static void main(String[] args) throws Exception {
        ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA.in")));
        @SuppressWarnings("unchecked")
        ArrayList<String> a = (ArrayList<String>) ois.readObject();
        for (String x : a) {
            int sum = 0;
            String num = "";
            for (int i = 0; i < x.length(); i++) {
                try {
                    sum += Integer.parseInt("" + x.charAt(i));
                    num += x.charAt(i);
                } catch (Exception e) {}
            }
            num = num.replaceFirst("^0+", "");
            if (num.isEmpty()) num = "0";
            System.out.println(num + " " + sum);
        }
        ois.close();
    }
    // Biden
}