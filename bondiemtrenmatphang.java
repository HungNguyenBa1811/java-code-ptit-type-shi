import java.util.Scanner;

class Point3D {
    private int x, y, z;
    public Point3D(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    public int getX() {
        return x;
    }
    public void setX(int x) {
        this.x = x;
    }
    public int getY() {
        return y;
    }
    public void setY(int y) {
        this.y = y;
    }
    public int getZ() {
        return z;
    }
    public void setZ(int z) {
        this.z = z;
    }
    public Point3D merge(Point3D o) {
        int _x = o.getX() - x;
        int _y = o.getY() - y;
        int _z = o.getZ() - z;
        return new Point3D(_x, _y, _z);
    }
    public int dot(Point3D o) {
        return x * o.getX() + y * o.getY() + z * o.getZ();
    }
    public Point3D cross(Point3D o) {
        int _x = y * o.getZ() - z * o.getY();
        int _y = z * o.getX() - x * o.getZ();
        int _z = x * o.getY() - y * o.getX();
        return new Point3D(_x, _y, _z);
    }
    public static boolean check(Point3D p1, Point3D p2, Point3D p3, Point3D p4) {
        Point3D AB = p1.merge(p2);
        Point3D AC = p1.merge(p3);
        Point3D AD = p1.merge(p4);
        Point3D ACxAD = AC.cross(AD);
        if (AB.dot(ACxAD) == 0)
            return true;
        return false;
    }
}

public class bondiemtrenmatphang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0) {
            Point3D p1 = new Point3D(sc.nextInt(),sc.nextInt(),sc.nextInt());
            Point3D p2 = new Point3D(sc.nextInt(),sc.nextInt(),sc.nextInt());
            Point3D p3 = new Point3D(sc.nextInt(),sc.nextInt(),sc.nextInt());
            Point3D p4 = new Point3D(sc.nextInt(),sc.nextInt(),sc.nextInt());
            
            if(Point3D.check(p1,p2,p3,p4)){
                System.out.println("YES");
            } else{
                System.out.println("NO");
            }
        }
        sc.close();
    }
    // Biden
}
