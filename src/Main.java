import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("What do you want to name your Tamagotchi? ");
        String name = scanner.nextLine();

        Tamagotchi tama = new Tamagotchi(name);
        System.out.println("\nYour Tamagotchi " + name + " has been born!\n");

        while (tama.getAlive()) {
            tama.printStats();
            System.out.println("What do you want to do?");
            System.out.println("1. Feed " + name);
            System.out.println("2. Greet (let "+ name+ " speak)");
            System.out.println("3. Teach " + name +" a new word");
            System.out.println("4. Do Nothing");
            System.out.print("Pick a number (1-4): ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    tama.feed();
                    break;
                case "2":
                    tama.speak();
                    break;
                case "3":
                    System.out.print("Which new word do you want to teach " + tama.name + "? ");
                    String newWord = scanner.nextLine();
                    tama.teach(newWord);
                    break;
                case "4":
                    System.out.println(name + " väntar lite...");
                    break;
                default:
                    System.out.println("Invalid Choice, try again.");
                    continue; // hoppa tick() if wrong choice
            }

            // Time passes and hunger and boredom increases
            tama.tick();
        }

        System.out.println("\n💀 " + name + " has died... Game over 💔");
        scanner.close();
    }
}
