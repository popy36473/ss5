import java.util.Scanner;

public class b3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String password = sc.nextLine();

        String regex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$!%]).{8,}$";

        System.out.println(password.matches(regex) ? "Mật khẩu hợp lệ" : "Mật khẩu không hợp lệ");
    }
}