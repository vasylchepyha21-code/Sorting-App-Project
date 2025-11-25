package com.example.sorting_app;

import static org.junit.Assert.*;

import org.junit.Test;

public class SortingAppCornerCasesTest {

    @Test
    public void testZeroArguments() {
        // emulate running with 0 args
        SortingApp.main(new String[]{});
    }

    @Test
    public void testOneArgument() {
        SortingApp.main(new String[]{"5"});
    }

    @Test
    public void testTenArguments() {
        SortingApp.main(new String[]{"1","2","3","4","5","6","7","8","9","10"});
    }

    @Test
    public void testMoreThanTenArguments() {
        try {
            SortingApp.main(new String[]{
                    "1","2","3","4","5","6","7","8","9","10","11"
            });
            fail("Expected System.exit or an error message");
        } catch (Exception ignored) {}
    }
}
