package JavaPrograms;
import java.util.Scanner;

public class RangeNumbers {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter start number: ");
        int start = sc.nextInt();

        System.out.print("Enter end number: ");
        int end = sc.nextInt();

        for (int i = start; i <= end; i++) {
            System.out.print(i + " ");
        }
    }
}

