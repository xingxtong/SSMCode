package com.xingtong.spring02aop;

import com.xingtong.spring02aop.cal.Inte;
import org.junit.jupiter.api.Test;
import org.springframework.aop.support.AopUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AOPtest {

    /**
     * AOP实现
     * 1.导入AOP依赖（Boot 4 里是 spring-boot-starter-aspectj）
     * 2.写切面 @Aspect + @Before/@After...
     * 3.容器给 i2 生成代理对象，注入进来的就是代理
     */

    //自动注入
    @Qualifier("i2")        //指定某个组件
    @Autowired              //被切入后，容器中使用的就是代理对象
    Inte inte;

    @Test
    public void test1(){
//        System.out.println(inte);
//        System.out.println("class      = " + inte.getClass());
//        System.out.println("isAopProxy = " + AopUtils.isAopProxy(inte));
//        System.out.println("isCglib    = " + AopUtils.isCglibProxy(inte));
        System.out.println("结果        = " + inte.sub(5,3));
    }

}
