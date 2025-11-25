package Animals;

public class Fish extends Animal {

    protected boolean saltwater;

    public Fish() {
        super();
        this.saltwater = false;
    }

    public Fish(String name, int age, double weight, boolean saltwater) {
        super(name, age, weight);
        this.saltwater = saltwater;
    }

    public Fish(String name) {
        super(name);
        this.saltwater = false;
    }

    @Override
    public void eat() {
        System.out.println(name + " the fish is eating flakes.");
    }

    @Override
    public void makeVoice() {
        System.out.println(name + " makes no audible sound.");
    }

    public boolean isSaltwater() { return saltwater; }
    public void setSaltwater(boolean saltwater) { this.saltwater = saltwater; }

    @Override
    public String toString() {
        return "Fish{" + super.toString() + ", saltwater=" + saltwater + "}";
    }
}
