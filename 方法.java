public class 方法 {//刮胡刀刮胡刀好多好多的话 
    public static void main(String[] 参数) {
        // 调用无参数方法
        打招呼();
        
        // 调用带参数方法
        计算和(5, 3);
        
        // 调用有返回值方法
        int 结果 = 获取最大值(10, 20);
        System.out.println("最大值:" + 结果);
    }
    
    // 无参数无返回值
    static void 打招呼() {
        System.out.println("你好，我是方法");
    }
    
    // 带参数无返回值
    static void 计算和(int 数字1, int 数字2) {
        System.out.println("和:" + (数字1 + 数字2));
    }
    
    // 带参数有返回值
    static int 获取最大值(int 甲, int 乙) {
        if (甲 > 乙) {
            return 甲;
        } else {
            return 乙;
        }
    }
}