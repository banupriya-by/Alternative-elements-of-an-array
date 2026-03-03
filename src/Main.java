import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter array size: ");
        int size = scanner.nextInt();

        int[] array = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.println("Enter value : ");
            array[i] = scanner.nextInt();
        }

        for (int j = 0; j < size; j++) {
            if (j % 2 == 0) {
                System.out.print(array[j] + " ");
            }
        }
    }
}