


/* 封装目的
数据安全	
隐藏细节 	
容易维护 	
控制权限 */


// 1️⃣ 封装：手机的内部零件藏起来，只给你看该看的
class 手机 {
    private String 芯片型号 = "A16";      // 内部零件，不让你直接改
    private int 电量 = 100;              // 电量私有，不能直接改
    /*封装的东西不一定放在私有类里，也可以放在其他地方
    //比如
    public class 人 {
    private String 秘密;  // 私有属性
    // ✅ 自己的方法可以改
    public void 自己的方法() {
    
} */
    
    // 公共方法：你可以通过这些方法操作手机
    public void 充电() {
        电量 = 100;
        System.out.println("充电中...电量100%");
    }
    
    public void 用手机() {
        if (电量 > 0) {
            电量 = 电量 - 10;
            System.out.println("玩手机，剩余电量：" + 电量 + "%");
        } else {
            System.out.println("没电了，请充电");
        }
    }
    
    public String 看型号() {
        return "手机型号：" + 芯片型号;  // 只能看，不能改
    }
}

// 2️⃣ 继承：智能手机继承了手机的所有功能
class 智能手机 extends 手机 {
    private String 系统 = "iOS 18";  // 智能手机自己的功能
    
    public void 刷视频() {
        System.out.println("正在刷短视频");
    }
    
    public void 自拍() {
        System.out.println("咔嚓！美美哒自拍");
    }
    
    @Override  // 重写父类方法
    public void 用手机() {
        System.out.println("📱 智能手机：上网、玩游戏、看视频...");
    }
}

// 3️⃣ 多态：都是手机，但用起来不一样
class 老年机 extends 手机 {
    @Override
    public void 用手机() {
        System.out.println("📞 老年机：打电话、发短信");
    }
    
    public void 手电筒() {
        System.out.println("🔦 打开手电筒");
    }
}

// 运行测试
public class 三大特性_封装_继承_多态 {
    public static void main(String[] args) {
        System.out.println("========== 封装测试 ==========");
        手机 我的手机 = new 手机();
        // 我的手机.芯片型号 = "X90";  ❌ 错误！私有属性不能直接改
        // 我的手机.电量 = 50;          ❌ 错误！私有属性不能直接改
        
        我的手机.看型号();     // ✅ 只能看
        我的手机.充电();       // ✅ 通过方法操作
        我的手机.用手机();     // ✅ 通过方法操作
        System.out.println();
        
        System.out.println("========== 继承测试 ==========");
        智能手机 苹果 = new 智能手机();
        苹果.充电();           // 继承自手机
        苹果.用手机();         // 继承自手机（但被重写了）
        苹果.刷视频();         // 智能手机自己的功能
        苹果.自拍();           // 智能手机自己的功能
        System.out.println();
        
        System.out.println("========== 多态测试 ==========");
        手机 手机1 = new 智能手机();  // 父类指向子类
        手机 手机2 = new 老年机();     // 父类指向子类
        
        手机1.用手机();  // 执行智能手机的用手机方法
        手机2.用手机();  // 执行老年机的用手机方法
        
        // 手机1.刷视频();  ❌ 错误！父类没有这个方法
        // 手机2.手电筒();  ❌ 错误！父类没有这个方法
    }
}