package com.example.sorting_app;


import java.util.Arrays;

public class Sorter {
    public int[] sort(int[] values) {
        int[] copy = Arrays.copyOf(values, values.length);
        Arrays.sort(copy);
        return copy;
    }
}

