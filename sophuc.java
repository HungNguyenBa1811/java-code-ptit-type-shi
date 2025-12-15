import java.util.*;

class ComplexNum {
    private long rel, im;
    public ComplexNum() {
    }
    public ComplexNum(long rel, long im) {
        this.rel = rel;
        this.im = im;
    }
    public long getRel() {
        return rel;
    }
    public void setRel(long rel) {
        this.rel = rel;
    }
    public long getIm() {
        return im;
    }
    public void setIm(long im) {
        this.im = im;
    }
    public ComplexNum cong(ComplexNum o) {
        ComplexNum res = new ComplexNum();
        res.setRel(rel + o.getRel());
        res.setIm(im + o.getIm());
        return res;
    }
    public ComplexNum nhan(ComplexNum o) {
        ComplexNum res = new ComplexNum();
        res.setRel(rel * o.getRel() - im * o.getIm());
        res.setIm(im * o.getRel() + rel * o.getIm());
        return res;
    }
    @Override
    public String toString() {
        if (im < 0) 
            return String.format("%d - %di", rel, -im);
        return String.format("%d + %di", rel, im);
    }
}

public class sophuc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            ComplexNum a = new ComplexNum(sc.nextLong(), sc.nextLong());
            ComplexNum b = new ComplexNum(sc.nextLong(), sc.nextLong());
            ComplexNum c = (a.cong(b)).nhan(a);
            ComplexNum d = (a.cong(b)).nhan(a.cong(b));
            System.out.println(c + ", " + d);
        }
        sc.close();
    }
    // Biden
}
