
package Animals;

public class Main {
    public static void main(String[] args) {

        Dog dog = new Dog("Buddy", 3, 15.5, true, "Labrador");
        Pigeon pigeon = new Pigeon("Sky", 1, 0.5, "White", true);
        Blowfish blowfish = new Blowfish("Puffy", 2, 1.2, true, 5);

        System.out.println(dog);
        dog.makeVoice();
        dog.eat();
        dog.fetch();

        System.out.println();

        System.out.println(pigeon);
        pigeon.makeVoice();
        pigeon.eat();
        pigeon.deliverMessage();

        System.out.println();

        System.out.println(blowfish);
        blowfish.makeVoice();
        blowfish.eat();
        blowfish.inflate();
    }
}
