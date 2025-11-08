package exp04;

import java.util.Scanner;

public class E4_10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("رشته را وارد کنید: ");
        String text = in.nextLine();

        System.out.println("زیررشته‌های ممکن:");
        for (int i = 0; i < text.length(); i++) {
            for (int j = i + 1; j <= text.length(); j++) {
                System.out.println(text.substring(i, j));
            }
        }
    }
}
