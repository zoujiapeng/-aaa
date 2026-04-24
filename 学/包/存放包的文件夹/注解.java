package 学.包.存放包的文件夹;
import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)

@Target(ElementType.METHOD)
public @interface 注解 {
    String 内容() default "";
}