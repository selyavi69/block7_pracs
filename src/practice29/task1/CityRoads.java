package practice29.task1;

import java.util.Scanner;

public class CityRoads {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.err.println("Введите количество городов (от 0 до 100) и нажмите Enter.");
        int n = in.nextInt();
        if (n > 0) {
            System.err.printf("Введите матрицу дорог: %d строк по %d чисел (1 — есть дорога, 0 — нет).%n", n, n);
        }
        int roads = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int connection = in.nextInt();
                if (i < j && connection == 1) roads++;
            }
        }
        System.out.println(roads);
    }
}
