package Animals;

public class Pigeon extends Bird {

    private boolean homing;

    public Pigeon() {
        super();
        this.homing = false;
    }

    public Pigeon(String name, int age, double weight, String featherColor, boolean homing) {
        super(name, age, weight, featherColor);
        this.homing = homing;
    }

    public Pigeon(String name, boolean homing) {
        super(name);
        this.homing = homing;
    }

    @Override
    public void eat() {
        System.out.println(name + " the pigeon is eating breadcrumbs.");
    }

    @Override
    public void makeVoice() {
        System.out.println(name + " coos softly.");
    }

    public void deliverMessage() {
        System.out.println(name + " is flying to deliver a message!");
    }

    public boolean isHoming() { return homing; }
    public void setHoming(boolean homing) { this.homing = homing; }

    @Override
    public String toString() {
        return "Pigeon{" + super.toString() + ", homing=" + homing + "}";
    }
}
