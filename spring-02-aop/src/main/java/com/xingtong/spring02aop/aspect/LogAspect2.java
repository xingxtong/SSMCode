package com.xingtong.spring02aop.aspect;


import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * 对于多切面来说，可以调整套壳的顺序
 * 使用Order注解：
 * @Order([数字])
 * 里面的数字越小，优先级越高，数字越大，优先级越低
 * 也就是数字越小，就在越外层
 */
@Order()
@Component  //容器
@Aspect     //切面
public class LogAspect2 {
    /**
     * 多切面:
     * 当只有一个切面的时候
     * 就是在目标对象外层套了一个代理对象的壳
     * 每多一个切面，就是在目标对象外套一层代理，这里的目标对象也有可能是一个代理对象
     * 于是多切面的时候就是套多层壳
     * 在每一层壳里执行的时候：前置->目标对象执行->返回/异常->后置
     */
    @Pointcut("execution(int com.xingtong.spring02aop.cal.Inte.*(int,int ))")
    public void model(){}

    @Before("model()")
    public void logBefore(){
        System.out.println("权限开启");
    }

    @After("model()")
    public void logAfter(){
        System.out.println("权限关闭");
    }

    @AfterReturning("model()")
    public void logReturn(){
        System.out.println("权限成功返回");
    }

    @AfterThrowing("model()")
    public void logThrow(){
        System.out.println("权限异常");
    }

}
