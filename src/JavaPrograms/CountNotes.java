package JavaPrograms;
import java.util.Scanner;

public class CountNotes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter amount: ");
        int amount = sc.nextInt();

        int notes2000 = amount / 2000;
        amount %= 2000;

        int notes500 = amount / 500;
        amount %= 500;

        int notes200 = amount / 200;
        amount %= 200;

        int notes100 = amount / 100;
        amount %= 100;

        int notes50 = amount / 50;
        amount %= 50;

        int notes20 = amount / 20;
        amount %= 20;

        int notes10 = amount / 10;

        System.out.println("2000 Notes: " + notes2000);
        System.out.println("500 Notes: " + notes500);
        System.out.println("200 Notes: " + notes200);
        System.out.println("100 Notes: " + notes100);
        System.out.println("50 Notes: " + notes50);
        System.out.println("20 Notes: " + notes20);
        System.out.println("10 Notes: " + notes10);
    }
}