package UnitTests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Task5 {

    public boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    @ParameterizedTest
    @ValueSource(ints = {2019, 2021, 2022})
    void testNormalYear(int year) {
        assertFalse(isLeapYear(year));
    }

    @ParameterizedTest
    @ValueSource(ints = {1600, 2000, 2020})
    void testLeapYear(int year) {
        assertTrue(isLeapYear(year));
    }

    @ParameterizedTest
    @ValueSource(ints = {1900, 2100})
    void testBy100(int year) {
        assertFalse(isLeapYear(year));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 4, 400})
    void testEdgeCases(int year) {
        assertTrue(isLeapYear(year));
    }
}