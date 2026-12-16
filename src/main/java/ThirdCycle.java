import java.util.Scanner;

public class ThirdCycle {

    public static void guessTheNumber(Scanner myScanner){
        int secret = (int)(Math.random() * 100) + 1;
        System.out.println("Здравствуйте, угадайте какое число загадано от 1 до 100: ");
        int numberUser = myScanner.nextInt();
        int counter = 10;
        System.out.println(secret);

        while (secret != numberUser) {
            if (counter > 0) {
                System.out.println(secret > numberUser ? "Больше" : "Меньше");
            }
            counter = counter - 1;
            System.out.println("У вас осталось " + counter + " попыток");
            System.out.println("Загадайте еще раз: ");
            numberUser = myScanner.nextInt();
        }
        System.out.print("Поздравляю, у вас получилось одгадать!!");
    }
}

//Программа загадывает случайное число от 1 до 100. Пользователь угадывает, программа подсказывает «больше/меньше»,
// пока не угадает. В конце — сколько попыток потребовалось.
