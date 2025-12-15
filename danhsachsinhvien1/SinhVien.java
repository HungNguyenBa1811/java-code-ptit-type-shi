package danhsachsinhvien1;

import java.util.*;
import java.io.*;
import java.text.*;

public class SinhVien implements Serializable{
    private String ma, ten, lop;
    private Date ngaysinh;
    private float gpa;

    public SinhVien(int id, String ten, String lop, String ngaySinh, float gpa) throws ParseException {
        this.ma = String.format("B20DCCN%03d", id);
        this.ten = ten;
        this.lop = lop;
        this.ngaysinh = (new SimpleDateFormat("dd/MM/yyyy")).parse(ngaySinh);
        this.gpa = gpa;
    }
    @Override
    public String toString(){
        return ma + " " + ten + " " + lop + " " + (new SimpleDateFormat("dd/MM/yyyy")).format(ngaysinh) + " " + String.format("%.2f", gpa);
    }
    // Biden
}