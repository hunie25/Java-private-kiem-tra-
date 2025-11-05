package Bai1;
import java.util.Scanner;

public class bai1 {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Nhap chuoi: ");
            String s = sc.nextLine();

            String letters = s.replaceAll("[^a-zA-Z]", "");
            boolean isUnique = true;
            for (int i = 0; i < letters.length(); i++) {
                char c = letters.charAt(i);
                if (letters.indexOf(c) != letters.lastIndexOf(c)) {
                    isUnique = false;
                    break;
                }
            }
            System.out.println(isUnique);

            int spaceCount = 0;
            for (char c : s.toCharArray()) {
                if (c == ' ') {
                    spaceCount++;
                }
            }
            System.out.println("So ky tu khoang trang: " + spaceCount);

            String reversed = new StringBuilder(s).reverse().toString();
            System.out.println( reversed);

            sc.close();
        }
    }


