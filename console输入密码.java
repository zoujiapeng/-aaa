import java.io.Console;

public class console输入密码 {
    public static void main(String[] args) {
        Console console = System.console();
      
        char[] 密码 = console.readPassword("请输入密码：");
        
        if ("123".equals(new String(密码))) {
            console.printf("登录成功！\n");
        } else {
            console.printf("密码错误\n");
        }
    }
}