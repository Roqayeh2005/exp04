package exp04;

import java.util.Scanner;

public class E4_2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("رشته را وارد کنید: ");
        String text = in.nextLine();

        String reverse = "";
        for (int i = text.length() - 1; i >= 0; i--) {
            reverse += text.charAt(i);
        }

        System.out.println("رشته‌ی معکوس: " + reverse);
    }
}
