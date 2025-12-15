package danhsachsinhvien1;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException, FileNotFoundException, ClassNotFoundException {
        FileInputStream fis = new FileInputStream("SV.in");
        ObjectInputStream ois = new ObjectInputStream(fis);
        @SuppressWarnings("unchecked")
        ArrayList <SinhVien> list = (ArrayList<SinhVien>) ois.readObject();
        for(SinhVien sv : list){
            System.out.println(sv);
        }
        ois.close();
    }
    // Biden
}