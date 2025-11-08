package exp04;

import java.util.Scanner;

public class E4_6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("رشته را وارد کنید: ");
        String text = in.nextLine();

        String result = "";
        for (int i = 0; i < text.length(); i++) {
            if (i == 0 || text.charAt(i) != text.charAt(i - 1))
                result += text.charAt(i);
        }

        System.out.println("رشته بدون تکرارهای متوالی: " + result);
    }
}
