import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String list = "";
        int sumOfHabits = 0;
        while (true) {

            System.out.println("1 - добавить привычку");
            System.out.println("2 - показать список");
            System.out.println("3 - выход");
            System.out.print("Выбери: ");
            int n = Integer.parseInt(scanner.nextLine());
            if (n == 1) {
                System.out.print("Название привычки: ");
                String habit = scanner.nextLine();
                sumOfHabits++;
                list = list + sumOfHabits + ". " + habit + "\n";


            } else if (n == 2) {
                System.out.println("Твои привычки: ");
                System.out.print(list);
                System.out.println("Всего: " + sumOfHabits);
            } else if (n == 3) {
                System.out.println("Пока!");
                break;
            } else {
                System.out.println("Такой команды нет.");
            }

        }

//        int sumOfHabits = 0;
//        String list = "";
//
//        while (true) {
//            System.out.println("Введите привычку(пустая строка – закончить):");
//            String habit = scanner.nextLine();
//            if (habit.equals("")) {
//                break;
//            }
//            sumOfHabits = sumOfHabits + 1;
//            list = list + sumOfHabits + ". " + habit + "\n";
//
//        }
//        System.out.println("Твои привычки:");
//        System.out.print(list);
//        System.out.println("Всего: " + sumOfHabits);

    }
}