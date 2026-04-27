import java.util.Random;
import java.util.Scanner;

public class b4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();

        int n = sc.nextInt();

        if (n < 1 || n > 1000) {
            System.out.println("Độ dài không hợp lệ");
            return;
        }

        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            result.append(chars.charAt(rd.nextInt(chars.length())));
        }

        System.out.println(result);
    }
}