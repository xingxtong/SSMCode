package com.xingtong.spring01ioc.config;

import com.xingtong.spring01ioc.condition.MacCondition;
import com.xingtong.spring01ioc.condition.WinCondition;
import com.xingtong.spring01ioc.testclass.Person;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.*;

//@Conditional(WinCondition.class)       //也可以写在类上
@Configuration      //告诉容器这是一个配置类
public class PersonConfig {

    /**
     * @return
     * @Scope 调整组件的作用域
     * 1.:"prototype    非单实例
     * （容器启动的时候不会创建非单实例组件的对象，什么时候获取，什么时候创建）
     * 2.:"singleton    单实例（默认）
     * （容器启动的创建）（容器启动完成之前启启动）
     * @Lazy：懒加载(单例的前提下) 3.:request       同一个请求单实例
     * 4.:session       同一个会话单实例
     */
    @Scope
    //通过Bean去往容器注册一个组件,注解参数可以是组件名
    @Bean("persons")
    private static Person person() {
        Person person = new Person();
        person.setAge(10);
        person.setSex(false);
        person.setName("absd");
        return person;
    }

    //条件注册
    @Conditional(WinCondition.class)
    @Bean("win")
    private static Person bill() {
        Person person = new Person();
        person.setName("比尔");
        person.setSex(true);
        person.setAge(70);
        return person;
    }

    @Conditional(MacCondition.class)
    @Bean("mac")
    private static Person jaopus() {
        Person person = new Person();
        person.setName("乔布斯");
        person.setSex(true);
        person.setAge(80);
        return person;
    }

    /**
     * @Primary（主组件）
     * 指定一个组件为默认使用
     * 如果出现多个相同类型的组件的情况下，优先使用被设置为默认的组件
     * 基本上是容器实在没办法了，才会调用这个主组件
     * @return
     */

    @Primary
    @ConditionalOnMissingBean(name="mac")   //当没有名字为win的Bean时，注册这个类
    @Bean("Linux")
    private static Person linus(){
        Person person = new Person();
        person.setName("利纳斯");
        person.setSex(true);
        person.setAge(50);
        return person;
    }


    @ConditionalOnBean(name="win")          //有win的时候就显示
    @Bean("peach")
    private static Person peach(){
        Person person = new Person();
        person.setName("布吉岛");
        person.setSex(true);
        person.setAge(30);
        return person;
    }
}
