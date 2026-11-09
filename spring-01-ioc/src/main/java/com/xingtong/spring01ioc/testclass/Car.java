package com.xingtong.spring01ioc.testclass;


import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.Data;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;

import javax.security.auth.DestroyFailedException;
import javax.security.auth.Destroyable;


/**
 * BeanPostProcessor：Bean外挂修改器
 * 这是一个接口
 *
 */


@Data
public class Car implements InitializingBean, DisposableBean {
    @UUID
    String uid;
    int price;
    String name;
    int size;
    Cat cat;

    public Car(){
        System.out.println("构造器");
    }

    public void initCar(){
        System.out.println("初始化");
    }

    public void destroyCar(){
        System.out.println("销毁完成");
    }

    @Autowired
    public void setCar(Cat cat1){
        System.out.println("自动注入");
        this.cat=cat1;
    }

    /**
     * 构造器后置处理钩子
     *
     */

    @PostConstruct
    public void postConstruct(){
        System.out.println("构造器后置钩子");
    }

    /**
     * 销毁预处理钩子：
     */

    @PreDestroy
    public void preDestroy(){
        System.out.println("销毁预处理");
    }

    /**
     *  属性设置之后调用：set赋值完成
     * @throws Exception
     */

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("属性设置之后");
    }

    @Override
    public void destroy() throws DestroyFailedException {
        System.out.println("销毁");
    }
}
