package com.example.sorting_app;


import static org.junit.Assert.assertArrayEquals;

import java.util.Arrays;
import java.util.Collection;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

@RunWith(Parameterized.class)
public class SorterTest {

    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][] {
            { new int[]{}, new int[]{} },
            { new int[]{1}, new int[]{1} },
            { new int[]{3,1}, new int[]{1,3} },
            { new int[]{5,4,3,2,1}, new int[]{1,2,3,4,5} }
        });
    }

    private final int[] input;
    private final int[] expected;

    public SorterTest(int[] input, int[] expected) {
        this.input = input;
        this.expected = expected;
    }

    @Test
    public void testSorting() {
        Sorter sorter = new Sorter();
        assertArrayEquals(expected, sorter.sort(input));
    }
}
