package Session5;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class Gioi1 {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        String matkhau;
        System.out.println("Nhập mật khẩu:");
        System.out.println(">=8 kí tự, >=1 chữ cái hoa, >=1 chữ cái thường, >=1 ký tự số, >= 1 kí tự đặc biệt");
        matkhau = sn.nextLine();
        Pattern p = Pattern.compile("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%!]).{8,}$");
        Matcher m = p.matcher(matkhau);
        if (m.matches()) {
            System.out.println("Mật khẩu hợp lệ");
        } else {
            System.out.println("Mật khẩu không hợp lệ");
        }
    }
}



