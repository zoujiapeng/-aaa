package 学.测试;
import java.io.*;
import java.util.Arrays;   

public class 超级计算器 {
    public static void main(String[] args) { 
        File dir = new File(".");
        Arrays.stream(dir.listFiles()).forEach(System.out::println);
    }
}
