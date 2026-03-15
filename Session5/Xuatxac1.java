package Session5;

import java.util.Scanner;
import java.util.*;

public class Xuatxac1 {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        String chuoi = "";
        String daonguoc = "";
        while (true) {
            System.out.println("********** MENU **********");
            System.out.println("1. Nhập chuỗi");
            System.out.println("2. Đếm số ký tự thường, hoa, số, đặc biệt");
            System.out.println("3. Đảo ngược chuỗi");
            System.out.println("4. Kiểm tra Palindrome");
            System.out.println("5. Chuẩn hóa chuỗi (Xóa khoảng trắng dư thừa,viết hoa chữ cái đầu");
            System.out.println("6. Thoát");
            System.out.println("**************************");
            System.out.print("Lựa chọn của bạn: ");
            int n;
            do {
                n = sn.nextInt();
                if (n < 1 || n > 6) {
                    System.out.println("Lựa chọn trong khoảng [1-6]. Nhập  lại:");
                }
            } while (n < 1 || n > 6);
            if (n == 1) {
                sn.nextLine();
                System.out.print("Nhập chuỗi: ");
                chuoi = sn.nextLine();
                System.out.println();

            } else if (n == 2) {
                if (chuoi.isEmpty()) {
                    System.out.println("Chuỗi rỗng");
                } else {
                    int hoa = 0, thuong = 0, so = 0, dacbiet = 0;
                    for (int i = 0; i < chuoi.length(); i++) {
                        if (chuoi.charAt(i) >= 'A' && chuoi.charAt(i) <= 'Z') {
                            hoa++;
                        } else if (chuoi.charAt(i) >= 'a' && chuoi.charAt(i) <= 'z') {
                            thuong++;
                        } else if (chuoi.charAt(i) >= '0' && chuoi.charAt(i) <= '9') {
                            so++;
                        } else {
                            dacbiet++;
                        }
                    }
                    System.out.printf("Số kí tự thường %d\n", thuong);
                    System.out.printf("Số kí tự hoa %d\n", hoa);
                    System.out.printf("Số chữ số %d\n", so);
                    System.out.printf("Số kí tự đặc biệt %d\n", dacbiet);
                }
                System.out.println();

            } else if (n == 3) {
                daonguoc = "";
                System.out.println("Chuỗi đảo ngược:");
                for (int i = chuoi.length() - 1; i >= 0; i--) {
                    System.out.print(chuoi.charAt(i));
                    daonguoc += chuoi.charAt(i);
                }

                System.out.println("\n");
            } else if (n == 4) {
                if (chuoi.equals(daonguoc)) {
                    System.out.println("Palindrome");
                } else {
                    System.out.println("Không phải Palindrome");
                }
                System.out.println();
            } else if (n == 5) {
                chuoi = chuoi.trim();
                chuoi = Character.toUpperCase(chuoi.charAt(0)) + chuoi.substring(1);
                System.out.println("Chuỗi sau khi chuẩn hóa: " + chuoi);
                System.out.println();
            } else {
                System.out.println("Tạm biệt!");
                System.exit(0);
            }
        }
    }
}
