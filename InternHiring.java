class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}

public class InternHiring {

    static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Not eligible for internship.");
        } else {
            System.out.println("Eligible for internship.");
        }
    }

    public static void main(String[] args) {
        try {
            checkAge(16);   // Change to 18 or above to test eligible case
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}