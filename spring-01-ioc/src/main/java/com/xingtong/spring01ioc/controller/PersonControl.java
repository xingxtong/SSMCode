package com.xingtong.spring01ioc.controller;

import com.xingtong.spring01ioc.dao.BaseDao;
import com.xingtong.spring01ioc.service.PersonService;
import com.xingtong.spring01ioc.testclass.Person;
import jakarta.annotation.Resource;
import lombok.Data;
import lombok.ToString;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Map;

@ToString
@Data
@Controller
public class PersonControl {

    /**
     *  流程：
     *  1.按照类型，找这个组件（先按照类型，再按照名字）
     *      1.1如果只找到一个，那就直接注入，名字无所谓
     *      1.2如果找到多个，再按名字（声明的变量的名字）找
     *          1.2.1找到了，直接注入
     *          1.2.2找不到就报错，
     */

    @Autowired          //自动注入      原理：Spring调用容器的getBean()
    PersonService personService;

    /**
     * 由于它是一个list
     * 所以会找所有匹配的组件，放在一起
     *
     * @Autowired 可以输入一个参数（如下），输入这个后，即使没有成功注入也不报错
     */
    @Autowired(required = false)
    List<Person> personList;

    /**
     *  这是一个map
     *  自动注入就会以组件名为key，组件为value，填充一个map进去
     */

    @Autowired
    Map<String,Person> personMap;

    /**
     * 1.@Resource也是自动注入
     * 2.@Resource具有更强的通用性，而@Autowired更像是第三方工具（Spring独有的）
     * 3.但是它不能设置为没有也行（也就是require=false）
     */
    @Resource
    BaseDao baseDao;
}
