import java.util.Scanner;

public class miniConstructor{

    public static void main(String[] args){

        Scanner myScaner = new Scanner(System.in);
        System.out.print("Здравствуйте, Напишите ваще имя: ");
        String userName = myScaner.nextLine();

        System.out.print("Введите ваш возраст: ");
        int userAge = myScaner.nextInt();
        int primerUser = 100;

        if (primerUser >= userAge){
            int finalAge = primerUser - userAge;
            System.out.print("наша программа говорит, вам еще жить и жить " + finalAge + " лет до 100");
        } else {
            int mudrAge = userAge - primerUser;
            System.out.print("ого, вы настоящий мудрец уже " + mudrAge + " лет");
        }
    }
}