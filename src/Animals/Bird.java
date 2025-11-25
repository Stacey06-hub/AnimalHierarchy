package Animals;

public class Bird extends Animal {

    protected String featherColor;

    public Bird() {
        super();
        this.featherColor = "Grey";
    }

    public Bird(String name, int age, double weight, String featherColor) {
        super(name, age, weight);
        this.featherColor = featherColor;
    }

    public Bird(String name) {
        super(name);
        this.featherColor = "Grey";
    }

    @Override
    public void eat() {
        System.out.println(name + " the bird is pecking seeds.");
    }

    @Override
    public void makeVoice() {
        System.out.println(name + " chirps.");
    }

    public String getFeatherColor() { return featherColor; }
    public void setFeatherColor(String featherColor) { this.featherColor = featherColor; }

    @Override
    public String toString() {
        return "Bird{" + super.toString() + ", featherColor='" + featherColor + "'}";
    }
}
