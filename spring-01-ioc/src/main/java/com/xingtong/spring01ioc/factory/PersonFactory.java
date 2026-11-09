package com.xingtong.spring01ioc.factory;

import com.xingtong.spring01ioc.testclass.Person;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.stereotype.Component;

@Component
//实现FactoryBean接口

/**
 * 对于factoryBean在容器中的组件来说
 * 实际类型是造出来的组件
 * 而组件名就是类名
 */
public class PersonFactory implements FactoryBean<Person> {

    /**
     *调用次方法给容器创建对象
     * @return
     * @throws Exception
     */
    @Override
    public @Nullable Person getObject() throws Exception {
        System.out.println("制造一个Person对象");
        return new Person();
    }

    /**
     * 说明造的对象的类型
     * @return
     */

    @Override
    public @Nullable Class<?> getObjectType() {
        return Person.class;
    }

    /**
     * 是否为单例
     * true：单例
     * false：不是单例
     * @return
     */
    @Override
    public boolean isSingleton() {
        return FactoryBean.super.isSingleton();
    }
}
