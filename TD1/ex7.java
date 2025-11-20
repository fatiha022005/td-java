public final class Email {
    private final String value;

    public Email(String value) {
        if (value == null || !value.contains("@")) {
            throw new IllegalArgumentException();
        }
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public String toString() {
        return value;
    }
}

public class Main {
    public static void main(String[] args) {
        Email e1 = new Email("alice@example.com");
        System.out.println(e1);

        Email e2 = new Email("bobexample.com"); // provoque IllegalArgumentException
    }
}
