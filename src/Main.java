// TODO: Classe anonima: uma instancia de L Lawliet será criada mas 
// como ele é o L nao deve ser revelado seu nome verdadeiro na apresentacao
class Human {

    protected String name;

    public Human(String name) {
        this.name = name;
    }

    public void greet() {
        System.out.println("My name is " + name);
    }
}

class Main {
    public static void main(String[] args) {

        Human h1 = new Human("Mello");
        Human h2 = new Human("Near");

        h1.greet();
        h2.greet();
    }
}
