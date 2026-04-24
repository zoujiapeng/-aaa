public class 条件判断 {
    public static void main(String[] 参数) {
        int 分数 = 85;
        
        // if-else判断
        if (分数 >= 90) {
            System.out.println("优秀");
        } else if (分数 >= 60) {
            System.out.println("及格");
        } else {
            System.out.println("不及格");
        }
        
        // switch判断
        int 星期 = 3;
        switch (星期) {
            case 1:
                System.out.println("星期一");
                break;
            case 2:
                System.out.println("星期二");
                break;
            case 3:
                System.out.println("星期三");
                break;
            default:
                System.out.println("其他");
        }
    }
}