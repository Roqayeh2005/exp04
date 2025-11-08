package exp04;

import java.util.Scanner;

public class E4_4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("رشته را وارد کنید: ");
        String text = in.nextLine();

        String result = "";
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (Character.isLowerCase(ch))
                result += Character.toUpperCase(ch);
            else if (Character.isUpperCase(ch))
                result += Character.toLowerCase(ch);
            else
                result += ch;
        }

        System.out.println("نتیجه: " + result);
    }
}

