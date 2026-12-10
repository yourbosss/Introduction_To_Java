import java.util.Scanner;

public class SecondTask {
    //Напишите консольную программу, в которой пользователь вводит с клавиатуры число. Если число одновременно меньше 9 и больше 2,
    // то программа выводит "Число больше 5 и меньше 10". Иначе программа выводит сообщение "Неизвестное число".

    public static void start(Scanner myScanner) {

        System.out.print("Здравствуйте, введите целочисленное число до 20: ");
        int number = myScanner.nextInt();

        if (number < 9 && number > 2) {
            System.out.print("Число больше 5 и меньше 10");
        } else {
            System.out.print("Неизвестное число");
        }
    }
}