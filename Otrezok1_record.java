package lb_1;

public class Otrezok1_record {
    public static void main(String[] args) {
        Otrezok class1 = new Otrezok(1.0, 2.0, 4.0, 6.0);
        Otrezok_record record1 = new Otrezok_record(1.0, 2.0, 4.0, 6.0);

        class1.display();
        record1.display();
        System.out.println();

        System.out.println("изменяемость");

        System.out.println("Класс:");
        System.out.println("До изменения х1: " + class1.getX1());
        class1.setX1(10.0);
        System.out.println("После метода (class1.setX1(10.0)): " + class1.getX1());

        System.out.println("\nрекорд:");
        System.out.println("x1 = " + record1.x1());
        // record1.x1 = 10.0; // ошибка
        // record1.setX1(10.0); // нет сеттера
        System.out.println("Нельзя изменить, потому что нет сеттера и при обычно вводе выдается ошибка");
        System.out.println();

        System.out.println("присваивание объектов");

        Otrezok class2 = new Otrezok(0, 0, 3, 4);
        Otrezok class3 = class2; // копируется ссылка

        System.out.println("Класс:");
        System.out.println("class2 до изменения class3: " + class2.getX1());
        class3.setX1(100); // Меняем class3
        System.out.println("меняем class3");
        System.out.println("class2 после изменения class3: " + class2.getX1() + ", то есть class2 тоже изменился");

        Otrezok_record record2 = new Otrezok_record(0, 0, 3, 4);
        Otrezok_record record3 = record2; // Тоже копируется ссылка, но record неизменяем

        System.out.println("\n рекорд (неизменяемость защищает):");
        System.out.println("record2.x1() = " + record2.x1());
        System.out.println("record3.x1() = " + record3.x1());
    }
}
