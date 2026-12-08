public class Habit {
    private String name;
    private boolean done;

    public Habit(String name) {
        this.name = name;
        this.done = false;
    }

    public void markDone() {
        this.done = true;
    }

    public String getName() {
        return name;
    }

    public boolean isDone() {
        return done;
    }

    @Override
    public String toString() {
        if (done) {
            return "[x] " + name;
        } else {
            return "[ ] " + name;
        }
    }
}
