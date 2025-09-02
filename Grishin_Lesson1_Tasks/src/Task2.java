import java.util.Objects;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Погода в данный момент: ");
        String weather = in.nextLine();

        if (Objects.equals(weather, "Дождь"))
        {
            System.out.println("Беру с собой зонт");
        }
        else {
            System.out.println("Иду налегке");
        }
        System.out.println("Люблю гулять!");
    }
}
