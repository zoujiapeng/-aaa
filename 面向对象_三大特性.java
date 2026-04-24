// 封装：把数据藏起来，只暴露方法
class 学生 {
    private String 姓名;  // 私有属性，不能直接访问
    private int 年龄;
    
    // 构造方法
    public 学生(String 姓名, int 年龄) {
        this.姓名 = 姓名;
        this.年龄 = 年龄;
    }
    
    // 公共方法访问私有属性
    public String 获取姓名() {
        return 姓名;
    }
    
    public void 设置年龄(int 年龄) {
        if (年龄 > 0 && 年龄 < 150) {
            this.年龄 = 年龄;
        }
    }
    
    public void 显示信息() {
        System.out.println("姓名:" + 姓名 + ",年龄:" + 年龄);
    }
}

// 继承：大学生继承学生
class 大学生 extends 学生 {
    private String 专业;
    
    public 大学生(String 姓名, int 年龄, String 专业) {
        super(姓名, 年龄);  // 调用父类构造方法
        this.专业 = 专业;
    }
    
    public void 学习() {
        System.out.println("我在学" + 专业);
    }
}

// 运行测试
public class 面向对象_三大特性 {
    public static void main(String[] 参数) {
        System.out.println("=== 封装测试 ===");
        学生 小明 = new 学生("小明", 18);
        小明.显示信息();          // 通过方法访问
        小明.设置年龄(19);        // 通过方法修改
        小明.显示信息();
        
        System.out.println("\n=== 继承测试 ===");
        大学生 小李 = new 大学生("小李", 20, "计算机");
        小李.显示信息();   // 继承自父类
        小李.学习();       // 自己的方法
    }
}