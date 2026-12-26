import java.util.function.Predicate;

class Main {
    public static void main(String[] args) {

        Predicate<String> validator = new Predicate<String>() {

            @Override
            public boolean test(String victim) {
                return !victim.isBlank();
            }
        };

        System.out.println(validator.test("Mello"));
        System.out.println(validator.test(""));
    }
}
