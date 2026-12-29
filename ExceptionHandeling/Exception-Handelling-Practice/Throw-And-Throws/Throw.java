
public class Throw {
    static void checkAge(int age) {
        if (age < 18) {
            throw new IllegalArgumentException("Age must be 18 or above");
        } else {
            System.out.println("valid Age");
        }
    }

    public static void main(String[] args) {
        try {
            checkAge(10);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
