import java.util.Scanner;

public class Task7 {

    public static void reversePrint(int n, Scanner scanner) {
        if (n == 0) {
            return;
        }
        int value = scanner.nextInt();
        reversePrint(n - 1, scanner);
        System.out.print(value + " ");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        reversePrint(n, scanner);
    }
}