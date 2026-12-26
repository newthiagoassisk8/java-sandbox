class Human {

    private String name;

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
        Human h3 = new Human("L Lawliet") {
        private static final String CODENAME = "L";

            @Override
            public void greet() {
            System.out.println("My name is %s ".formatted(CODENAME));
            }

        };

        h1.greet();
        h2.greet();
        h3.greet();
    }
}
