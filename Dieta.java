package lb_1;
import java.util.Scanner;

public class Dieta {
    private Calorin product1;
    private Calorin product2;
    private Calorin product3;
    private int grams1;
    private int grams2;
    private int grams3;

    public void init() {
        this.product1 = new Calorin();
        this.product2 = new Calorin();
        this.product3 = new Calorin();
        this.grams1 = 0;
        this.grams2 = 0;
        this.grams3 = 0;
    }

    public Dieta() {
        init();
    }

    public void read() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ввод данных для продукта 1");
        product1.read();
        System.out.print("Введите количество грамм для продукта 1: ");
        grams1 = sc.nextInt();

        System.out.println("\nВвод данных для продукта 2");
        product2.read();
        System.out.print("Введите количество грамм для продукта 2: ");
        grams2 = sc.nextInt();

        System.out.println("\nВвод данных для продукта 3");
        product3.read();
        System.out.print("Введите количество грамм для продукта 3: ");
        grams3 = sc.nextInt();
    }


    public void display() {
        System.out.println("\nВся информация");

        System.out.println("\nПродукт 1:");
        product1.display();
        System.out.println("Количество грамм: " + grams1);

        System.out.println("\nПродукт 2:");
        product2.display();
        System.out.println("Количество грамм: " + grams2);

        System.out.println("\nПродукт 3:");
        product3.display();
        System.out.println("Количество грамм: " + grams3);

        System.out.println("\nОбщая ценность диеты: " + String.format("%.3f", allotn()));
        findBestProduct();
    }

    public double allotn() {
        double all_otn = 0.0;

        if (grams1 > 0){
            all_otn += product1.otn() * (grams1 / 100.0);
        }
        if (grams2 > 0) {
            all_otn += product2.otn() * (grams2 / 100.0);
        }
        if (grams3 > 0) {
            all_otn += product3.otn() * (grams3 / 100.0);
        }

        return all_otn;
    }


    public void findBestProduct() {
        double pr1 = product1.otn();
        double pr2 = product2.otn();
        double pr3 = product3.otn();

        if (pr1 <= pr2 && pr1 <= pr3) {
            System.out.println("Лучший продукт: Продукт 1. Его ценность: " + pr1);
        } else if (pr2 <= pr1 && pr2 <= pr3) {
            System.out.println("Лучший продукт: Продукт 2. Его ценность: " + pr2);
        } else {
            System.out.println("Лучший продукт: Продукт 3. Его ценность: " + pr3);
        }
    }

    public static void main(String[] args) {
        Dieta dieta = new Dieta();
        dieta.read();
        dieta.display();
    }
}