
//Вводится целочисленный массив размера N. Удалить из массива все элементы,
//встречающиеся менее трех раз, и вывести размер нового полученного массива и его
//содержимое.

import java.util.Scanner;
import java.util.ArrayList;

class Work_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> spis1 = new ArrayList<>();

        System.out.println("Введите числа через пробел:");
        String input = sc.nextLine();
        String[] spis = input.split("\\s+");

        for (String element : spis) {
            try {
                int n = Integer.parseInt(element);
                spis1.add(n);
            } catch (NumberFormatException e) {
                System.out.println("Некорректный ввод: " + element + ". Введите число:");

                while (true) {
                    String newInput = sc.nextLine();
                    try {
                        int n1 = Integer.parseInt(newInput);
                        spis1.add(n1);
                        break;
                    } catch (NumberFormatException ex) {
                        System.out.println("еще раз: ");
                    }
                }
            }
        }

        ArrayList<Integer> spis2 = new ArrayList<>();
        for (Integer i : spis1) {
            int c = 0;
            for (Integer j : spis1) {
                if (i.equals(j)) {
                    c++;
                }
            }
            if (c >= 3 && !spis2.contains(i)) {
                spis2.add(i);
            }
        }

        System.out.println("Числа, встречающиеся более 3 раз: " + spis2);
        System.out.println("Количество таких чисел: " + spis2.size());
    }
}


