class Validator {

    // Reject decimal values like 1.7, 5.0, etc.
    public static void checkForDecimal(String input) throws InvalidInputException {
        if (input.contains(".")) {
            throw new InvalidInputException("Decimal values are not allowed.");
        }
    }

    // Check if input contains only digits
    public static void checkOnlyDigits(String input) throws InvalidInputException {
        if (!input.matches("-?\\d+")) {
            throw new InvalidInputException("Characters or symbols are not allowed.");
        }
    }

    // Check if number is negative
    public static void checkNegativeNumber(int number) throws InvalidInputException {

        if (number == 0) {
            throw new InvalidInputException("Zero Numbers are not allowed.");
        } 
        else if (number < 0) {
            throw new InvalidInputException("Negative numbers are not allowed.");
        }

    }

    // Check if number is negative for array
    public static void checkNegativeNumberforArray(int number) throws InvalidInputException {
        if (number < 0) {
            throw new InvalidInputException("Negative numbers are not allowed.");
        }
    }

    public static int validateNumber(String input) throws InvalidInputException {

        checkForDecimal(input);     // NEW
        checkOnlyDigits(input);

        int num;

        try {
            num = Integer.parseInt(input);
        } catch (Exception e) {
            throw new InvalidInputException("Invalid number format.");
        }

        checkNegativeNumber(num);
        return num;
    }

    public static int validateNumberforArray(String input) throws InvalidInputException {

        checkForDecimal(input);     // NEW
        checkOnlyDigits(input);

        int num;

        try {
            num = Integer.parseInt(input);
        } catch (Exception e) {
            throw new InvalidInputException("Invalid number format.");
        }

        checkNegativeNumberforArray(num);
        return num;
    }
}
