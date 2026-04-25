public interface 接口
{
    void 抽象(); 
    default void  默认() {私有();}
    static void 静态()   {私有静态();}// 只   能通过接口名调用---接口.静态方法() 
    private void 私有() {...}//供默认方法用
    private static void 私有静态() {... }// 供内部静态 方法用    
}
类 a = new 类(){...}
public class 主类 { main(){a.抽象();a.默认();接口.静态();}}
//合并后的保守治疗抱了回来的. 
public class 测试 {
    public static void main(String[] args) {
        System.out.println("hello world");
    }
}

git init