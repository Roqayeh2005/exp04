package exp04;

import java.util.Scanner;

public class E4_12 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("عدد سه‌رقمی را وارد کنید: ");
        int num = in.nextInt();

        if (num < 100 || num > 999) {
            System.out.println("عدد باید سه رقمی باشد!");
            return;
        }

        String[] sadgan = {"", "صد", "دویست", "سیصد", "چهارصد", "پانصد", "ششصد", "هفتصد", "هشتصد", "نهصد"};
        String[] dahgan = {"", "ده", "بیست", "سی", "چهل", "پنجاه", "شصت", "هفتاد", "هشتاد", "نود"};
        String[] yekan = {"", "یک", "دو", "سه", "چهار", "پنج", "شش", "هفت", "هشت", "نه"};

        int sad = num / 100;
        int dah = (num / 10) % 10;
        int yek = num % 10;

        String result = sadgan[sad];
        if (dah > 0) result += " و " + dahgan[dah];
        if (yek > 0) result += " و " + yekan[yek];

        System.out.println("به حروف: " + result);
    }
}
