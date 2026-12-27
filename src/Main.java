import java.util.function.Predicate;
import java.util.ArrayList;
import java.util.List;
// Generics permite parametrizar tipos de dados, delegando
// ao consumidor da classe a definição do tipo utilizado
class DeathNote<T> {
    private List<T> victims = new ArrayList<>();

    public void write (T victim) {
        victims.add(victim);
    }

    public List<T> list() {
        return victims;
    }

}
class Human {
    String name;

    Human(String name) {
        this.name = name;
    }
}

class Main {
      public static void main(String[] args) {

        // Ao declarar dn1 com String como argumento de tipo,
// o método write() passa a aceitar apenas valores do tipo String.
        DeathNote<String> dn1 = new DeathNote<>();
        dn1.write("Mello");
        dn1.write("Near");

// Ao declarar dn2 com Human como argumento de tipo,
// o método write() passa a aceitar objetos do tipo Human
// ou de suas subclasses.
        DeathNote<Human> dn2 = new DeathNote<>();
        dn2.write(new Human("Light"));

        dn2.write(new Human("Misa"));

        System.out.println(dn1.list());

        dn2.list().forEach(human -> System.out.println(human.name));
    }
}

// Generics é, essencialmente, a parametrização de tipos de dados. Você delega a escolha do tipo ao consumidor, sem abrir mão da segurança de tipos oferecida pelo compilador.
