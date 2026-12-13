//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
// Online Java Compiler (Editor)
// Write and run Java online using this editor.

    enum Status {
        ALIVE,
        DEAD,
        UNKOWN
    }

    class Human {
        public String name;
        private Status status;

        public Human(String name, Status status) {
            this.name = name;
            this.status = status;
        }
        private void setStatus(Status status) {
            this.status = status;
        }

        public void die() {
            this.status = Status.DEAD;
        }

        public boolean isAlive() {
            return this.status == Status.ALIVE;
        }

        public void describe() {
            System.out.printf("%s | Status: %s%n", name, status);
        }

        @Override
        public String toString() {
            return "Human{" +
                    "name='" + name + '\'' +
                    ", status=" + status +
                    '}';
        }

    }
    class DeathNote {

        public void write(
                Human victim
        ) {
            write(victim, new HeartAttackStrategy());

        }
        public void write(
                Human victim,
                DeathCauseStrategy deathCause
        ) {

            victim.die();
            System.out.printf(
                    "%s | Cause of death: %s%n",
                    victim,
                    deathCause.describe()
            );

        }

        
    }

    interface DeathCauseStrategy {
        String describe();

    }

    class DrowingStrategy implements DeathCauseStrategy {
        @Override
        public String describe() {
            return "Drowning";
        }

    }

    class HeartAttackStrategy implements DeathCauseStrategy {
        @Override
        public String describe() {
            return "Heart attack";
        }
    }

    class Main {
        public static void main(String[] args) {
            Human h1 = new Human("Matsuda", Status.ALIVE);
            DeathNote ryukDeathNote = new DeathNote();
            h1.describe();
            
            ryukDeathNote.write(h1);
            h1.describe();

        }
    }

