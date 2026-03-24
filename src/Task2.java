import java.util.Scanner;

public class Task2 {

    public static int sum(int[] arr, int index) {
        if (index == arr.length) {
            return 0;
        }
        return arr[index] + sum(arr, index + 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] arr = new int[n];

        fillArray(arr, 0, scanner);
        int total = sum(arr, 0);
        double average = (double) total / n;

        System.out.println(average);
    }

    public static void fillArray(int[] arr, int index, Scanner scanner) {
        if (index == arr.length) {
            return;
        }

        arr[index] = scanner.nextInt();
        fillArray(arr, index + 1, scanner);
    }
}