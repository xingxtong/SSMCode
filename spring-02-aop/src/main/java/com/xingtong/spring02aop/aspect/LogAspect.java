package com.xingtong.spring02aop.aspect;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.util.Arrays;

@Component
@Aspect         //告诉Spring这是个切面
public class LogAspect {

    /**
     * Pointcut
     *相当于写个模板
     */

    @Pointcut("execution(int com.xingtong.spring02aop.cal.Inte.*(int,int))")
    public void addPointcut() {
        // 只用来复用表达式，方法体永远是空的
    }

    /**
     * 更强大的切面类：
     *
     */

    /**
     * 告诉Spring，以下方法何时何地运行
     * 何时：
     *      @Before在方法执行之前
     *      @AfterReturning方法执行正常返回结果运行
     *      @AfterThrowing方法抛出异常执行
     *      @After方法执行之后执行
     *      @Around 环绕方法，可以控制目标方法是否执行，修改目标方法参数、执行结果等。
     * 何地：
     *      切入点表达式：
     *          execution(方法全签名)：
     *              全签名(接口的)(中括号代表可以省略)：[public] int [com.xingtong.spring02aop.cal.Inte.]add(int,int) [throw (异常)];
     *              省略写法：int add(int,int)
     *              方法签名的方法名可以用通配符
     *                  "*"匹配所有该接口下的内容
     *                  ".."：
     *                      1.在形参位置：表示多个参数，任意类型
     *                      2.在包的位置（类型位置）：表示多个层级
     *
     * 注意：所有通知注解的 value 都不能空着！
     *      空着（或只写 @AfterThrowing）会被 Spring 判为 "is not a valid AspectJ annotation"，
     *      整个切面会被静默丢弃（只在 debug 日志里留一行），最后就是"一个方法都增强不到"。
     */


    /**
     * 每个类的形参列表：
     *      JoinPoint类(连接点): 包装了当前目标方法的所有信息
     * AfterReturning下的参数：
     *              Object result:用于接收返回的参数
     * AfterThrowing下的参数:
     *              Exception e:用于接收异常类
     */

    @Before("addPointcut()")
    public void logStart(JoinPoint joinPoint){
        /**
         * JoinPoint的方法：
         *                getSignature()获取方法全签名,类型为:Signature
         *                get
         *                getArgs() 获取目标方法传来的参数值
         *
         *
         * Signature：
         * 它有很多子类：
         *      MethodSignature方法：
         *                         getName() 获取方法名
         *                         getDeclaringType()获取接口类
         *                         getMethod()  获取更具体的方法名
         */
        MethodSignature signature = (MethodSignature)joinPoint.getSignature();
        Object[] args = joinPoint.getArgs();

        String string = signature.getMethod().toString();
        String name = signature.getName();
        Class declaringType = signature.getDeclaringType();

        System.out.println("[切面-日志]"+"方法名:"+name+" 参数列表："+ Arrays.toString(args) +"开始");
    }

    @After("addPointcut()")
    public void logEnd(){
        System.out.println("[切面-日志]结束");
    }

    /**
     * 这个注解里有个参数：
     *              returning:指定一个参数用来接收目标方法的返回值,(String类型)
     */
    @AfterReturning(value= "addPointcut()",returning = "result")
    public void logReturn(Object result){

        System.out.println("[切面-日志]返回"+" 值为："+result);
    }

    /**
     * 和上面的AfterReturning一样，想接收异常的时候：
     *              throwing:指定一个参数用来接收异常
     * 注意：这个异常的参数尽量写后面
     */
    @AfterThrowing(value = "addPointcut()",
    throwing = "e")
    public void logError(JoinPoint joinPoint,Exception e){

        System.out.println("[切面-日志]["+joinPoint.getSignature().getName()+"]异常"+" 异常信息为："+e.getMessage());
    }
}
