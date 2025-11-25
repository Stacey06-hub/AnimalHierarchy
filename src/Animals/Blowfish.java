package Animals;

public class Blowfish extends Fish {

    private int toxinLevel;

    public Blowfish() {
        super();
        this.toxinLevel = 1;
    }

    public Blowfish(String name, int age, double weight, boolean saltwater, int toxinLevel) {
        super(name, age, weight, saltwater);
        this.toxinLevel = toxinLevel;
    }

    public Blowfish(String name, int toxinLevel) {
        super(name);
        this.toxinLevel = toxinLevel;
    }

    @Override
    public void eat() {
        System.out.println(name + " the blowfish eats small crustaceans.");
    }

    @Override
    public void makeVoice() {
        System.out.println(name + " makes a bubbly sound.");
    }

    // Blowfish-specific method
    public void inflate() {
        System.out.println(name + " inflates itself as a defense!");
    }

    public int getToxinLevel() { return toxinLevel; }
    public void setToxinLevel(int toxinLevel) { this.toxinLevel = toxinLevel; }

    @Override
    public String toString() {
        return "Blowfish{" + super.toString() + ", toxinLevel=" + toxinLevel + "}";
    }
}
