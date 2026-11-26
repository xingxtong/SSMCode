package com.xingtong.spring02aop.proxy.dongtai;

import java.lang.reflect.Proxy;

public class DynamicProxy {

    //动态代理的标准使用方法
    public static Object dynamic(Object t){
        return Proxy.newProxyInstance(
                t.getClass().getClassLoader(),
                t.getClass().getInterfaces(),
                (proxy, method, args) ->{
                    System.out.println("动态代理启动成功");
                    System.out.println("方法："+method.getName()+" 启动，参数为："+args.toString());
                    Object invoke = method.invoke(t, args);
                    System.out.println("方法："+method.getName()+" 结束");
                    return invoke;
                }
        );
    }

}
