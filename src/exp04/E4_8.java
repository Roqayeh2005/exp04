package exp04;

import java.util.Scanner;

public class E4_8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("رشته را وارد کنید: ");
        String text = in.nextLine();

        String longest = "";
        for (int i = 0; i < text.length(); i++) {
            String current = "";
            for (int j = i; j < text.length(); j++) {
                char ch = text.charAt(j);
                if (current.indexOf(ch) != -1) break;
                current += ch;
                if (current.length() > longest.length())
                    longest = current;
            }
        }

        System.out.println("طولانی‌ترین زیررشته بدون تکرار: " + longest);
    }
}
