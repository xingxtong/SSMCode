package com.xingtong.spring01ioc.config;

import com.xingtong.spring01ioc.testclass.Cat;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
public class SourceConfig {

    /**
     * 声明一个标识符，在这个标识符的环境下，激活一个组件
     * @Profile("环境标识") 当这个标识被激活时，才会加入如下组件
     * 而这个value实际上是个数组，可以用{}放多个
     *
     * 想要用这个就要如下：
     * 1.定义环境标识，也就是Profile里的内容
     * 2.激活环境标识：
     *      明确告诉Spring当前处于什么环境
     *      否则就是 default 环境
     * 3.如果想切换环境，只需要在配置文件的spring.profiles.active:输入指定的环境标识即可
     *
     */
    @Profile({"dev"})
    @Bean
    public  Cat dev(){
        System.out.println("开发环境");
        Cat cat = new Cat();
        cat.setAge(10);
        cat.setName("c1");
        return cat;
    }

    @Profile("test")
    @Bean
    public  Cat test(){
        System.out.println("测试环境");
        Cat cat = new Cat();
        cat.setAge(20);
        cat.setName("c2");
        return cat;
    }
}
