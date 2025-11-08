package exp04;

import java.util.Scanner;

public class E4_3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("رشته را وارد کنید: ");
        String text = in.nextLine();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            int count = 0;

            for (int j = 0; j < text.length(); j++) {
                if (text.charAt(j) == ch)
                    count++;
            }

            if (count == 1) {
                System.out.println("اولین کاراکتر غیرتکراری: " + ch);
                return;
            }
        }

        System.out.println("هیچ کاراکتر غیرتکراری وجود ندارد.");
    }
}
