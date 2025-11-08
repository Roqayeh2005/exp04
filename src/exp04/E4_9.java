package exp04;

import java.util.Scanner;

public class E4_9 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("رشته را وارد کنید: ");
        String text = in.nextLine();

        String result = "";
        int count = 1;

        for (int i = 1; i <= text.length(); i++) {
            if (i < text.length() && text.charAt(i) == text.charAt(i - 1)) {
                count++;
            } else {
                result += text.charAt(i - 1) + String.valueOf(count);
                count = 1;
            }
        }

        System.out.println("رشته فشرده‌شده: " + result);
    }
}
