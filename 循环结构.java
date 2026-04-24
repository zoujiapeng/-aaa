public class 循环结构 {
    public static void main(String[] 参数) {
        System.out.println("=== for循环 ===");
        for (int i = 1; i <= 5; i++) {
            System.out.println("第" + i + "次");
        }
        
        System.out.println("=== while循环 ===");
        int 次数 = 1;
        while (次数 <= 3) {
            System.out.println("while第" + 次数 + "次");
            次数++;
        }
        
        System.out.println("=== do-while循环 ===");
        int 数字 = 1;
        do {
            System.out.println("do第" + 数字 + "次");
            数字++;
        } while (数字 <= 3);
    }
}