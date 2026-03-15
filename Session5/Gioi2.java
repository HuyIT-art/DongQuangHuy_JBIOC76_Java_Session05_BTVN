package Session5;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.util.Random;
public class Gioi2 {
    public static void main(String[] args){
        Scanner sn = new Scanner(System.in);
        int n;
        System.out.println("Nhap vao so nguyen n:");
        n = sn.nextInt();
        Random rd = new Random();
        System.out.println("Chương trình thực hiện tạo chuỗi:");
        System.out.println("Có độ dài "+n+" chứa [A-Z],[a-z],[0-9]");
        String hoa = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String thuong = "abcdefghijklmnopqrstuvwxyz";
        String so = "0123456789";
        String tatCa = hoa + thuong + so;
        StringBuilder chuoi = new StringBuilder();
        chuoi.append(hoa.charAt(rd.nextInt(hoa.length())));
        chuoi.append(thuong.charAt(rd.nextInt(thuong.length())));
        chuoi.append(so.charAt(rd.nextInt(so.length())));
        for (int i = 3; i < n; i++) {
            chuoi.append(tatCa.charAt(rd.nextInt(tatCa.length())));
        }
        for (int i = 0; i < n; i++) {
            int j = rd.nextInt(chuoi.length());
            char temp = chuoi.charAt(i);
            chuoi.setCharAt(i, chuoi.charAt(j));
            chuoi.setCharAt(j, temp);
        }
        System.out.println("Chuỗi thỏa mãn:");
        System.out.println(chuoi);
    }
}
