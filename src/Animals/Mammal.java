package Animals;

public class Mammal extends Animal {

    protected boolean hasFur;

    public Mammal() {
        super();
        this.hasFur = true;
    }

    public Mammal(String name, int age, double weight, boolean hasFur) {
        super(name, age, weight);
        this.hasFur = hasFur;
    }

    public Mammal(String name) {
        super(name);
        this.hasFur = true;
    }

    @Override
    public void eat() {
        System.out.println(name + " the mammal is eating.");
    }

    @Override
    public void makeVoice() {
        System.out.println(name + " makes a mammal sound.");
    }

    public boolean isHasFur() { return hasFur; }
    public void setHasFur(boolean hasFur) { this.hasFur = hasFur; }

    @Override
    public String toString() {
        return "Mammal{" + super.toString() + ", hasFur=" + hasFur + "}";
    }
}