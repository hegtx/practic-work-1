package lb_1;
import java.util.Scanner;
public class Otrezok {
    private double x1;
    private double y1;
    private double x2;
    private double y2;

    public void init() {
        this.x1 = 0.0;
        this.y1 = 0.0;
        this.x2 = 0.0;
        this.y2 = 0.0;
    }

    public Otrezok() {
        init();
    }

    public Otrezok(double x1, double y1, double x2, double y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    public void read() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите x1: ");
        this.x1 = sc.nextDouble();
        System.out.print("Введите y1: ");
        this.y1 = sc.nextDouble();
        System.out.print("Введите x2: ");
        this.x2 = sc.nextDouble();
        System.out.print("Введите y2: ");
        this.y2 = sc.nextDouble();
    }

    public double getX1() {
        return x1;
    }
    public double getY1() {
        return y1;
    }
    public double getX2() {
        return x2;
    }
    public double getY2() {
        return y2;
    }

    public void setX1(double x1) {
        this.x1 = x1;
    }
    public void setY1(double y1) {
        this.y1 = y1;
    }
    public void setX2(double x2) {
        this.x2 = x2;
    }
    public void setY2(double y2) {
        this.y2 = y2;
    }

    public void display() {
        System.out.println("Отрезок (класс):");
        System.out.println("Начальные координаты: (" + x1 + ", " + y1 + ")");
        System.out.println("Конечные координаты: (" + x2 + ", " + y2 + ")");
    }

    public double lenght() {
        return Math.sqrt(Math.pow((x2 - x1), 2) + Math.pow((y2 - y1), 2));
    }

    public Otrezok add(Otrezok other) {
        return new Otrezok(this.x1, this.y1, other.x2, other.y2);
    }
}



