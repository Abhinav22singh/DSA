import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        String a = sn.nextLine();
        String b = sn.nextLine();

        if (a.equalsIgnoreCase("happy")) {
            System.out.println("great");
        }

        if (b.equalsIgnoreCase("sad")) {
            System.out.println("great maybe");
        } else {
            System.out.println("wow");
        }

        sn.close();
    }
}