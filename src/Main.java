import java.util.List;
import java.util.ArrayList;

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

    public Human findHuman(String name) {

        for (Human human : victims) {
            if (human.getName().equals(name)) {
                return human;
            }
        }

        return null;
    }
}

public class Main {

    public static void main(String[] args) {

        DeathNote dn = new DeathNote();

        Human h1 = dn.findHuman("Light");
        Human h2 = dn.findHuman("Matsuda");

        System.out.println(h1.getName());
        System.out.println(h2.getName());
    }
}
