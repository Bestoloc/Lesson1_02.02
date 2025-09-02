import java.util.Scanner;

public class Task3 {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Количество оставшихся яиц: ");
        int eggs = in.nextInt();

        if (eggs >= 3){
            System.out.println("Рекомендую приготовить омлет.");
        }
        else {
            System.out.println("Рекомендую позавтракать бутербродами.");
        }
        System.out.println("Приятного аппетита!.");
    }
}
