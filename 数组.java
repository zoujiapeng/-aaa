public class 数组 {
    public static void main(String[] 参数) {
        // 声明并初始化数组
        int[] 分数 = {90, 85, 78, 92, 88};
        
        System.out.println("数组长度:" + 分数.length);
        
        // 遍历数组
        for (int i = 0; i < 分数.length; i++) {
            System.out.println("第" + (i+1) + "个分数:" + 分数[i]);
        }
        
        // 求和
        int 总和 = 0;
        for (int 单个分数 : 分数) {
            总和 = 总和 + 单个分数;
        }
        System.out.println("总分:" + 总和);
        System.out.println("平均分:" + (总和 / 分数.length));
    }
}