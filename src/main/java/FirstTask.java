import java.util.Scanner;

public class FirstTask {
    //Напишите консольную программу, в которой пользователь с клавиатуры вводит два числа.
    // А программа сранивает два введенных числа и выводит на консоль результат сравнения.





    public static void start(Scanner myScanner) {

        System.out.print("Здравствуйте,введите первое целочисленное число: ");
        int firstNumber = myScanner.nextInt();

        System.out.print("Отлично, напишите второе целочисленное число: ");
        int secondNumber = myScanner.nextInt();

        if (firstNumber == secondNumber) {
            System.out.print("бэйз, ваши числа равны, шалун");
        }
        else if (firstNumber > secondNumber) {
            System.out.print("окс, первое число больше второго");
        } else {
            System.out.print("окс, второе число больше первого");
        }
    }
}
