package lb_1;
import java.util.Scanner;
public record Otrezok_record(double x1, double y1, double x2, double y2){

    public static Otrezok_record readFromInput() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите x1: ");
        double x1 = sc.nextDouble();
        System.out.print("Введите y1: ");
        double y1 = sc.nextDouble();
        System.out.print("Введите x2: ");
        double x2 = sc.nextDouble();
        System.out.print("Введите y2: ");
        double y2 = sc.nextDouble();
        return new Otrezok_record(x1, y1, x2, y2);
    }

    public void display() {
        System.out.println("Отрезок (record):");
        System.out.println("Начальные координаты: (" + x1 + ", " + y1 + ")");
        System.out.println("Конечные координаты: (" + x2 + ", " + y2 + ")");
    }

    public double length() {
        return Math.sqrt(Math.pow((x2 - x1), 2) + Math.pow((y2 - y1), 2));
    }

    public Otrezok_record add(Otrezok_record other) {
        return new Otrezok_record(this.x1, this.y1, other.x2, other.y2);
    }
}
