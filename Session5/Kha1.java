package Session5;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
public class Kha1 {
    public static void main(String[] args){
        Scanner sn = new Scanner(System.in);
        String input;
        System.out.print("Nhập email: ");
        input = sn.nextLine();
        input = input.trim();
        Pattern p = Pattern.compile("^[a-zA-Z0-9._]+@[a-zA-Z0-9.]+\\.[a-zA-Z]{2,6}$");
        Matcher m = p.matcher(input);
        if(m.matches()){
            System.out.println("Email hợp lệ");
        }else{
            System.out.println("Email không hợp lệ");
        }
    }
}
