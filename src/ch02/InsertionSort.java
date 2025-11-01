package ch02;

import java.util.ArrayList;
import java.util.List;

public class InsertionSort {
    public static void sort(List<Integer> list, Integer length) {
        for (int i = 1; i < length; i++) {
            int key = list.get(i);
            int j = i - 1;
            while (j >= 0 && list.get(j) > key) {
                list.set(j + 1, list.get(j));
                j = j - 1;
            }
            list.set(j + 1, key);
        }
    }

    public static void inverseSort(List<Integer> list, Integer length) {
        for (int i = 1; i < length; i++) {
            int key = list.get(i);
            int j = i - 1;
            while (j >= 0 && list.get(j) < key) {
                list.set(j + 1, list.get(j));
                j = j - 1;
            }
            list.set(j + 1, key);
        }
    }
}

class Main {
    public static void main(String[] args) {
        final int N = 50;
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            list.add((int)(Math.random() * 100));
        }

        System.out.println("Before sorting");
        for (int i : list) {
            System.out.println(i);
        }

        //InsertionSort.sort(list, N);
        InsertionSort.inverseSort(list, N);

        System.out.println("\nAfter sorting");
        for (int i : list) {
            System.out.println(i);
        }
    }
}
