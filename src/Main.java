import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int sumOfHabits = 0;
        String list = "";
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Введите привычку(пустая строка – закончить):");
            String habit = scanner.nextLine();
            if (habit.equals("")) {
                break;
            }
            sumOfHabits = sumOfHabits + 1;
            list = list + sumOfHabits + ". " + habit + "\n";

        }
        System.out.println("Твои привычки:");
        System.out.print(list);
        System.out.println("Всего: " + sumOfHabits);

    }
}