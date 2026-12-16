class FirstException extends Exception {
    FirstException() {
        super("First exception");
    }
}

class SecondException extends Exception {
    SecondException() {
        super("Second exception");
    }
}

class ThirdException extends Exception {
    ThirdException() {
        super("Third exception");
    }
}

public class Exception6 {

    static void check(int n) throws FirstException,
            SecondException, ThirdException {

        if (n == 1)
            throw new FirstException();

        if (n == 2)
            throw new SecondException();

        if (n == 3)
            throw new ThirdException();
    }

    public static void main(String[] args) {
        try {
            check(2);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
