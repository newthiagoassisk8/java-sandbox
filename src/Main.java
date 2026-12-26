import java.util.List;
import java.util.ArrayList;

@FunctionalInterface
interface NameValidator {
    boolean validate(String name);
}

class DeathNote {

    private List<String> victims = new ArrayList<>();

    public void write(String name, NameValidator validator) {

        if (validator.validate(name)) {
            victims.add(name);
        } else {
            System.out.println("Invalid name");
        }
    }

    public List<String> list() {
        return victims;
    }
}

class Main {
    public static void main(String[] args) {

        DeathNote dn = new DeathNote();

        NameValidator validator = name -> name != null && !name.isBlank();

        dn.write("Mello", validator);
        dn.write("", validator);
        dn.write("Near", validator);

        System.out.println(dn.list());
    }
}
