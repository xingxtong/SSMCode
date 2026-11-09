package com.xingtong.spring02aop;

import com.xingtong.spring02aop.cal.Inte;
import com.xingtong.spring02aop.cal.InteImpl;
import com.xingtong.spring02aop.proxy.dongtai.DynamicProxy;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

@SpringBootTest
class Spring02AopApplicationTests {

    @Test
    void Test01(){
        Inte inte=new InteImpl();
        Inte dy = (Inte)DynamicProxy.dynamic(inte);
        System.out.println(dy.add(19,20));
    }

    @Test
    void contextLoads() {
        //原生对象
        Inte inte=new InteImpl();
        //动态代理机制是java原生支持的。

        /**
         * 创建动态代理
         * 需要传参三个：
         * ClassLoader loader       类加载器（目标对象）
         * Class<?>[] interfaces    目标类的接口
         * InvocationHandler h
         *              类似于拦截器，
         *              这是一个函数式接口，（可以用lambda表达式）
         *              它有三个参数：
         *                  proxy       代理对象
         *                  method      要调用的方法
         *                              内部的调用对象就用外部的对象即可
         *                  args        方法调用所所需要的参数
         */

        Inte o = (Inte)Proxy.newProxyInstance(
                inte.getClass().getClassLoader(),
                inte.getClass().getInterfaces(),
                (proxy, method, args) -> {
                    System.out.println("调用方法");
                    Object invoke = method.invoke(inte,args);
                    System.out.println("成功调用");
                    return invoke;
                }
        );
        System.out.println(o.add(10,20));

    }

}
