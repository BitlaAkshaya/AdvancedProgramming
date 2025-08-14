package exceptions;

public class InvalidInputException extends Exception {
    private String userInput;

    public InvalidInputException(String message) {
        super(message);
    }

    public InvalidInputException(String message, String userInput) {
        super(message);
        this.userInput = userInput;
    }

    public String getUserInput() {
        return userInput;
    }

    @Override
    public String toString() {
        return "InvalidInputException: " + getMessage() +
               (userInput != null ? " | Invalid value: " + userInput : "");
    }
}
