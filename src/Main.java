import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Habit> habits = new ArrayList<>();

        while (true) {
            System.out.println();
            System.out.println("1 - add a habit");
            System.out.println("2 - show the list");
            System.out.println("3 - mark a habit as done");
            System.out.println("4 - remove a habit");
            System.out.println("5 - exit");
            System.out.print("Choose: ");
            int command = Integer.parseInt(scanner.nextLine());

            if (command == 1) {
                System.out.print("Name of the habit: ");
                String name = scanner.nextLine();
                habits.add(new Habit(name));

            } else if (command == 2) {
                System.out.println("Your habits:");
                for (int i = 0; i < habits.size(); i++) {
                    System.out.println((i + 1) + ". " + habits.get(i));
                }
                System.out.println("Overall: " + habits.size());

            } else if (command == 3) {
                System.out.print("Number of the habit: ");
                int number = Integer.parseInt(scanner.nextLine());
                if (number >= 1 && number <= habits.size()) {
                    Habit habit = habits.get(number - 1);
                    habit.markDone();
                    System.out.println(habit.getName() + " is done");
                } else {
                    System.out.println("There is no habit with this number.");
                }

            } else if (command == 4) {
                System.out.print("Number of the habit: ");
                int number = Integer.parseInt(scanner.nextLine());
                if (number >= 1 && number <= habits.size()) {
                    Habit removed = habits.remove(number - 1);
                    System.out.println(removed.getName() + " is removed");
                } else {
                    System.out.println("There is no habit with this number.");
                }

            } else if (command == 5) {
                System.out.println("Bye!");
                break;

            } else {
                System.out.println("There is no command like this.");
            }
        }
    }
}
