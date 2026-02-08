import java.util.Scanner;

public class task02 {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Введите первую строку: ");
        String a = scan.nextLine();

        System.out.print("Введите вторую строку: ");
        String b = scan.nextLine();

        if (a == b)
            System.out.println("Строки идентичны");
         else
            System.out.println("Строки неидентичны");
    }
}
