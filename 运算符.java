public class 运算符 {
    public static void main(String[] 参数) {
        int 数字1 = 10;
        int 数字2 = 3;
        
        // 算术运算符
        System.out.println("加法:" + (数字1 + 数字2));
        System.out.println("减法:" + (数字1 - 数字2));
        System.out.println("乘法:" + (数字1 * 数字2));
        System.out.println("除法:" + (数字1 / 数字2));
        System.out.println("取余:" + (数字1 % 数字2));
        
        // 比较运算符
        System.out.println("大于? " + (数字1 > 数字2));
        System.out.println("等于? " + (数字1 == 数字2));
        
        // 逻辑运算符
        boolean 条件1 = true;
        boolean 条件2 = false;
        System.out.println("与运算:" + (条件1 && 条件2));
        System.out.println("或运算:" + (条件1 || 条件2));
    }
}