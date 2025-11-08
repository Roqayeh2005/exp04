package exp04;

import java.util.Scanner;

public class E4_5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("رشته را وارد کنید: ");
        String text = in.nextLine();

        int sum = 0;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= '0' && ch <= '9')
                sum += ch - '0';
        }

        System.out.println("مجموع ارقام: " + sum);
    }
}
