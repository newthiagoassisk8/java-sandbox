import java.util.function.Predicate;

class Main {
    public static void main(String[] args) {


        Predicate<String> validator = victim -> !victim.isBlank();

        System.out.println(validator.test("Mello"));
        System.out.println(validator.test(""));
    }
}
