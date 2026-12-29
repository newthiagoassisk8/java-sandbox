import java.util.List;
import java.util.ArrayList;
import java.util.Optional;

class Human {

    private final String name;

    public Human(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class DeathNote {

    private final List<Human> victims = new ArrayList<>(
        List.of(
            new Human("Light"),
            new Human("Mello"),
            new Human("L")
        )
    );

    public Optional<Human> findHuman(String name) {

        for (Human human : victims) {
            if (human.getName().equals(name)) {
                return Optional.of(human);
            }
        }

        return Optional.empty();
    }
}

public class Main {

    public static void main(String[] args) {

        DeathNote dn = new DeathNote();

        Optional<Human> h1 = dn.findHuman("Light");
        Optional<Human> h2 = dn.findHuman("Matsuda");

        if (h1.isPresent()) {
            System.out.println(h1.get().getName());
        } else {
            System.out.println("Humano não encontrado");
        }

        if (h2.isPresent()) {
            System.out.println(h2.get().getName());
        } else {
            System.out.println("Humano não encontrado");
        }
    }
}
