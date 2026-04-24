import java.util.*;                                   //第一步：导入java.util包
public class ScannerDemo {                              
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);           //第二步：创建Scanner对象 


        if (sc.hasNext("\\d{11}")) {
            String phone = sc.next("\\d{11}");
            System.out.println("✅ 输入正确！手机号：" + phone);
        } else {
            String wrong = sc.next(); 
            System.out.println("❌ 输入错误！'" + wrong + "' 不是11位数字");
        }





        
        System.out.println("请输入多个数字（空格隔开，输入 end 结束）：");
        
        while (sc.hasNext()) {
            if (sc.hasNextInt()) {
                int num = sc.nextInt();
                System.out.println("读到：" + num);
            } else {
                String word = sc.next();
                if (word.equals("end")) {
                    break;  // 输入end就跳出
                } else {
                    System.out.println("'" + word + "' 不是数字，已跳过");
                }
            }
        }
        sc.close();
        
        // 注意: System.console() 在IDE中无法使用,只能在真实命令行环境中运行
        // 如果需要在IDE中测试,请注释掉下面的代码
        /*
        java.io.Console console = System.console();
        
        if (console != null) {
            // 必须在真实命令行运行,IDE里用不了
            String username = console.readLine("用户名：");
            char[] password = console.readPassword("密码："); 
            
            System.out.println("用户名：" + username);
            System.out.println("密码长度：" + password.length);
        } else {
            System.out.println("\n⚠️  提示: System.console() 在IDE中无法使用");
            System.out.println("   请在命令行中运行此程序以使用控制台输入功能");
        }
        */

        // 输入时不显示
       
       
       




















}
}





   
        
        
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
  
