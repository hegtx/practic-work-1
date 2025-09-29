package lb_1;

public class Otrezok_1 {
    public static void main(String[] args) {
        Otrezok otrezok1 = new Otrezok();
        otrezok1.read();
        otrezok1.display();
        System.out.println("Длина отрезка: " + otrezok1.lenght());
        Otrezok otrezok2 = new Otrezok();
        otrezok2.read();
        otrezok2.display();
        Otrezok otrezok3 = otrezok1.add(otrezok2);
        otrezok3.display();

    }
}