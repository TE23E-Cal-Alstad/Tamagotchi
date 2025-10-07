import java.util.ArrayList;
import java.util.Random;

public class Tamagotchi {
    private int hunger;
    private int boredom;
    private ArrayList<String> words;
    private boolean isAlive;
    private Random generator;
    public String name;

    // Constructor
    public Tamagotchi(String name) {
        this.name = name;
        this.hunger = 0;
        this.boredom = 0;
        this.words = new ArrayList<>();
        this.isAlive = true;
        this.generator = new Random();
        // Add a standard word so that speak() works instantly
        this.words.add("Hello!");
    }

    // Feeds tamagotchin
    public void feed() {
        hunger -= 2;
        if (hunger < 0) hunger = 0;
        System.out.println(name + " eats and looks satisfied!");
    }

    // Teaches tamagotchin a new word
    public void teach(String word) {
        words.add(word);
        System.out.println(name + " was taught the new word \"" + word + "\"!");
        reduceBoredom();
    }

    // Tamagotchin says a random word
    public void speak() {
        int index = generator.nextInt(words.size());
        System.out.println(name + " says: \"" + words.get(index) + "\"");
        reduceBoredom();
    }

    // Reduces boredom
    private void reduceBoredom() {
        boredom -= 2;
        if (boredom < 0) boredom = 0;
    }

    // Increases hunger and boredom, is called upon every "tick"
    public void tick() {
        hunger++;
        boredom++;
        if (hunger > 10 || boredom > 10) {
            isAlive = false;
        }
    }

    // Writes out statistics
    public void printStats() {
        System.out.println("\n--- Status för " + name + " ---");
        System.out.println("Hunger: " + hunger);
        System.out.println("Boredom: " + boredom);
        System.out.println("Alive: " + (isAlive ? "Yes" : "No"));
        System.out.println("------------------------------\n");
    }

    // Returns if the Tamagotchi is alive
    public boolean getAlive() {
        return isAlive;
    }
}
