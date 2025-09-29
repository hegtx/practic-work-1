package lb_1;
import java.util.Scanner;
public class Calorin {
    private int gramm;
    private double cost;

    public void init(){
        this.gramm = 0;
        this.cost = 0.0;
    }
    public Calorin(){
        init();
    }
    public Calorin(int gramm, double cost){
        this.gramm = gramm;
        this.cost = cost;
    }
    public void read() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите калорийность продукта на 100 гр: ");
        this.gramm = sc.nextInt();
        System.out.print("Введите стоимость 100 гр продукта: ");
        this.cost = sc.nextDouble();
    }


    public void display() {
        System.out.println("Калорийность на 100 гр: " + gramm + " ккал");
        System.out.println("Стоимость 100 гр: " + cost + " руб");
        System.out.println("Ценность: " + String.format("%.3f", otn()));
    }
    public double otn(){
        return cost / gramm;
    }
}

