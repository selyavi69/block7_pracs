package practice32.task1;

import java.util.Scanner;
import java.util.Arrays;

public class JohnsonTrotter {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        if (n < 0) throw new IllegalArgumentException("Размер должен быть неотрицательным");
        int[] numbers = new int[n];
        int[] direction = new int[n + 1];
        Arrays.fill(direction, -1);
        for (int i = 0; i < n; i++) numbers[i] = i + 1;

        do {
            System.out.println(Arrays.toString(numbers));
        } while (next(numbers, direction));
    }

    private static boolean next(int[] numbers, int[] direction) {
        int position = -1;
        int largest = 0;
        for (int i = 0; i < numbers.length; i++) {
            int value = numbers[i];
            int neighbor = i + direction[value];
            if (neighbor >= 0 && neighbor < numbers.length
                    && value > numbers[neighbor] && value > largest) {
                largest = value;
                position = i;
            }
        }
        if (position == -1) return false;

        int neighbor = position + direction[largest];
        numbers[position] = numbers[neighbor];
        numbers[neighbor] = largest;
        for (int value = largest + 1; value < direction.length; value++) {
            direction[value] = -direction[value];
        }
        return true;
    }
}
