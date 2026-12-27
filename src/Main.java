// TODO: Entender melhor Generics
import java.util.function.Predicate;
import java.util.List;
import java.util.ArrayList;

class DeathNote<T> {
    private List<T> victims = new ArrayList<>();

    public void write (T victim) {
        victims.add(victim);
    }

    public List<T> list() {
        return victims;
    }

}

class Human<T> {
    public T name;
    public Human(T name) {
        this.name = name;
    
    }

}

class Main {
      public static void main(String[] args) {

        DeathNote<String> dn1 = new DeathNote<>();
        dn1.write("Mello");
        dn1.write("Near");

        DeathNote<Human> dn2 = new DeathNote<>();
        dn2.write(new Human("Light"));
        dn2.write(new Human("NEar"));
        dn2.write(new Human("Mello"));

        // TODO:Entender essa lambda
        dn2.list().forEach(human -> System.out.println(human.name));
    }
}
