package Session5;
import java.util.Scanner;
public class Kha2 {
    public static void main(String[] args){
        Scanner sn = new Scanner(System.in);
        String chuoi1 = "Hello";
        StringBuffer chuoi2 = new StringBuffer("Hello");
        StringBuilder chuoi3 = new StringBuilder("Hello");
        long start1 = System.currentTimeMillis();
        for (int i = 0; i < 100000; i++) {
            chuoi1 = chuoi1+ "World";
        }
        long end1 = System.currentTimeMillis();
        System.out.println("Thời gian chạy của String:"+(end1-start1));
        long start2 = System.currentTimeMillis();
        for (int i = 0; i < 100000; i++) {
            chuoi2.append("World");
        }
        long end2 = System.currentTimeMillis();
        System.out.println("Thời gian chạy của StringBuffer:"+(end2-start2));
        long start3 = System.currentTimeMillis();
        for (int i = 0; i < 100000; i++) {
            chuoi3.append("World");
        }
        long end3 = System.currentTimeMillis();
        System.out.println("Thời gian chạy của StringBuilder:"+(end3-start3));
    }
}
