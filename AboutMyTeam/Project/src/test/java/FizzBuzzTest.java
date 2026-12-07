import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FizzBuzzTest {
    @Test
    void returnsFizzForMultiplesOfThree() {
        assertEquals("Fizz", FizzBuzz.convert(3));
    }

    @Test
    void returnsBuzzForMultiplesOfFive() {
        assertEquals("Buzz", FizzBuzz.convert(5));
    }

    @Test
    void returnsFizzBuzzForMultiplesOfThreeAndFive() {
        assertEquals("FizzBuzz", FizzBuzz.convert(15));
    }

    @Test
    void returnsNumberAsTextWhenNotDivisibleByThreeOrFive() {
        assertEquals("7", FizzBuzz.convert(7));
    }
}