public class ValidationResult {
    public static ValidationResult invalid(String documentIsNull) {
        return null;
    }

    public boolean isValid() {
        return true;
    }
}
