package practice29.paths;

import java.util.Scanner;

public class ShortestPaths {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.err.println("Введите количество вершин (от 1 до 100) и нажмите Enter.");
        int n = in.nextInt();
        System.err.printf("Введите матрицу весов: %d строк по %d чисел. 0 означает отсутствие дуги.%n", n, n);
        int infinity = 1_000_000;
        int[][] distance = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int weight = in.nextInt();
                distance[i][j] = weight == 0 ? infinity : weight;
            }
        }
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    distance[i][j] = Math.min(distance[i][j], distance[i][k] + distance[k][j]);
                }
            }
        }
        for (int[] row : distance) {
            for (int j = 0; j < n; j++) {
                if (j > 0) System.out.print(" ");
                System.out.print(row[j] == infinity ? 0 : row[j]);
            }
            System.out.println();
        }
    }
}
