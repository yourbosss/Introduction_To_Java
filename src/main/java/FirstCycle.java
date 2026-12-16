import java.util.Scanner;

public class FirstCycle {

    public static void Calculate(Scanner myScanner) {

        System.out.println("Здравствуйте, введите целочисленное число N: ");
        int N = myScanner.nextInt();
        int result = 0;

        for (int i = 0; i <= N; i++) {
            result = result + i;
            System.out.println("Результат сложение равен на " + i + " шаге равен " + result);
        }
    }
}
//Пользователь вводит N, программа считает 1 + 2 + ... + N.