import java.util.Scanner;

public class ThridTask {

    public static void start(Scanner myScanner) {

        System.out.println("Введите номер операции:  1.Сложение  2.Вычитание  3.Умножение: ");
        int numberOperation = myScanner.nextInt();

        if (numberOperation >= 4) {
            System.out.print("Неизвестное значение, повторите попытку.");
            System.exit(0);
        }

        System.out.println("Введите первое целочисленное число: ");
        int firstNumber = myScanner.nextInt();
        System.out.println("Введите второе целочисленное число: ");
        int secondNumber = myScanner.nextInt();

            switch (numberOperation) {
                case 1:
                    System.out.print("Результат операции: " + (firstNumber + secondNumber));
                    break;
                case 2:
                    System.out.print("Результат операции: " + (firstNumber - secondNumber));
                    break;
                case 3:
                    System.out.print("Результат операции" + (firstNumber * secondNumber));
                    break;
            }
        }
    }





















