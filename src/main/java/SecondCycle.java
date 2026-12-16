import java.util.Scanner;

public class SecondCycle{

    public static void multiplicationTable(Scanner myScanner){

        System.out.println("Здравствуйте, введите ширину таблицы умножения (до 9): ");
        int widht = myScanner.nextInt();
        int result;
        System.out.println("Таблица умножения");


        for (int i = 1; i <= widht; i++) {
            for (int j = 1; j <= widht; j++) {
               result = i * j;
               System.out.println(i + " * " + j + " = " + result + "\t");
            }
        }
    }
}
//Таблица умножения.