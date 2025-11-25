package com.example.sorting_app;

import java.util.Arrays;

public class SortingApp {

    public static void main(String[] args) {
    	if (args.length > 10) {
    	    System.err.println("Too many arguments (max = 10)");
    	    throw new IllegalArgumentException("Too many arguments");
    	}


        if (args.length == 0) {
            System.out.println("No arguments provided");
            return;
        }

        int[] numbers = new int[args.length];

        try {
            for (int i = 0; i < args.length; i++) {
                numbers[i] = Integer.parseInt(args[i]);
            }
        } catch (NumberFormatException e) {
            System.err.println("All arguments must be integers");
            System.exit(1);
        }

        Sorter sorter = new Sorter();
        int[] sorted = sorter.sort(numbers);

        System.out.println(Arrays.toString(sorted));
    }
}
