public final class FizzBuzz {
    private FizzBuzz() {
        // Utility class
    }

    /**
     * Converts a number according to the FizzBuzz rules.
     *
     * @param number the number to convert
     * @return "FizzBuzz" for multiples of 3 and 5, "Fizz" for multiples of 3,
     *         "Buzz" for multiples of 5, or the number as text otherwise
     */
    public static String convert(int number) {
        if (number % 3 == 0 && number % 5 == 0) {
            return "FizzBuzz";
        }
        if (number % 3 == 0) {
            return "Fizz";
        }
        if (number % 5 == 0) {
            return "Buzz";
        }
        return String.valueOf(number);
    }
}