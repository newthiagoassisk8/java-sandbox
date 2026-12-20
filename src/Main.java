//TODO: Delegar morte de humano para uma outra thread para estudo de conceito
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

enum Status {
        ALIVE,
        DEAD,
        UNKOWN
    }

class DeathNoteEntry {
    private final Human victim;
    private final DeathCauseStrategy cause;
    
    private final LocalDateTime writtenAt;

    public DeathNoteEntry(Human victim, DeathCauseStrategy cause) {
        this.victim = victim;
        this.cause = cause;
        this.writtenAt = LocalDateTime.now();
    }

    @Override
public String toString() {
    return "Victim: %s | Cause: %s | Written at: %s"
        .formatted(victim.getName(), cause.describe(), writtenAt);
}
 
    
    
}

    class Human {
        public String name;
        private Status status;

        public Human(String name, Status status) {
            this.name = name;
            this.status = status;
        }
        public String getName() {
            return name;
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
        return "NAME: %s | Status: %s".formatted(name, status);
        }

    }
    class DeathNote {
        private List<DeathNoteEntry> entries = new ArrayList<>();

        public void write(
                Human victim
        ) {
            write(victim, new HeartAttackStrategy());

        }
        public void listEntries() {
        for (DeathNoteEntry entry: entries) {
            System.out.println(entry);
        }
    }
        public void write(
                Human victim,
                DeathCauseStrategy deathCause
        ) {
            DeathNoteEntry entry = new DeathNoteEntry(victim, deathCause);

            victim.die();
            entries.add(entry);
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
            ryukDeathNote.listEntries();

        }
    }


