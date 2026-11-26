package com.xingtong.spring02aop.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;


@Aspect
@Component
public class AroundAspect {

    @Pointcut("execution(int com.xingtong.spring02aop.cal.InteImpl.*(int ,int))")
    public void point(){

    }

    /**
     * @Around环绕通知固定写法如下：
     * public void aroundBefore(ProceedingJoinPoint joinPoint) throws Throwable
     *
     * 这个虽然好用，但是有个坑：
     * 如果某一个环绕在处理异常的时候把异常直接处理或者吃了，上层就捕获不到异常了，所以异常要throw到上层
     */

    /**
     * ProceedingJoinPoint 可推进的joinPoint，方法有：
     *            proceed() 继续执行目标方法，类似反射的method.invoke，同样有返回值(Object)
     *            getArgs()
     */

    @Around("point()")
    public Object aroundBefore(ProceedingJoinPoint joinPoint) throws Throwable{
        Object[] args = joinPoint.getArgs();
        Object proceed = joinPoint.proceed(args);
        return proceed;
    }
}
