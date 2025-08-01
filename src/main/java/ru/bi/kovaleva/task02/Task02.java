package ru.bi.kovaleva.task02;

public class Task02 {

    public static void main(String[] args) {

        int[][] arr = {
                {1, 8, 2, 2, 13},
                {6,7, 33, 1, 12},
                {3, 2, 24, 5, -2},
                {75, 68, 9, 5, 0},
                {2, 88, 55, -5, 56}
        };

        Integer min = null;

        for (int i = 0; i < arr.length; i++) {
            int first = arr[i][i];
            int second = arr[i][arr.length - 1 - i];

            if (i != args.length / 2) {
                if (min == null || first < min) {
                    min = first;
                }

                if (second < min) {
                    min = second;
                }
            }
        }

        System.out.println("Минимальный элемент диагонали: " + min);
    }
}
