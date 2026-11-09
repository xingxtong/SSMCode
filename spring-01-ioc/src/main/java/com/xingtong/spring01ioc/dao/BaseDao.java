package com.xingtong.spring01ioc.dao;

import com.xingtong.spring01ioc.testclass.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

@Repository     //持久层
public class BaseDao {
    Person person;

    /**
     * 构造器注入
     * Spring自动去容器中找到 构造器所需要的所有参数的组件值
     * Spring的官方推荐这样注入
     * @param person
     */
    public BaseDao(Person person){
        this.person=person;
    }

    /**
     * set注入
     * set也可以设置Autowired,会往形参放东西，其余和普通的都一样
     * 对于形参，也可以设置@Qualifier()如下：
     */
    @Autowired
    public void setPerson(@Qualifier("win") Person person) {
        this.person = person;
    }
}
