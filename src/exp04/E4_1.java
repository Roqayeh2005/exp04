package exp04;

import java.util.Scanner;

public class E4_1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("رشته را وارد کنید: ");
        String text = in.nextLine();

        System.out.print("کاراکتر مورد نظر: ");
        char ch = in.next().charAt(0);

        int count = 0;
        for (char c : text.toCharArray()) {
            if (c == ch)
                count++;
        }

        System.out.println("تعداد تکرار " + ch + " = " + count);
    }
}
