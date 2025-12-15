import java.util.*;

class Rectangle {
    private double width;
    private double height;
    private String color;
    public Rectangle() {
        this(1, 1, "");
    }
    public Rectangle(double width, double height, String color) {
        this.width = width;
        this.height = height;
        this.color = color;
    }
    public double getWidth() {
        return this.width;
    }
    public void setWidth(double width) {
        this.width = width;
    }
    public double getHeight() {
        return this.height;
    }
    public void setHeight(double height) {
        this.height = height;
    }
    public String getColor() {
        return this.color;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public double findArea() {
        return width * height;
    }
    public double findPerimeter() {
        return (width + height) * 2;
    }
    public String chuanHoa() {
        return color.substring(0, 1).toUpperCase() + color.substring(1).toLowerCase();
    }

    @Override
    public String toString() {
        if (width > 0 && height > 0) {
            return String.format("%d %d %s", (int) findPerimeter(), (int) findArea(), chuanHoa());
        } else {
            return "INVALID";
        }
    }
}

public class khaibaolophinhchunhat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Rectangle a = new Rectangle(sc.nextDouble(), sc.nextDouble(), sc.next());
        System.out.print(a);
        sc.close();
    }
    // Biden
}