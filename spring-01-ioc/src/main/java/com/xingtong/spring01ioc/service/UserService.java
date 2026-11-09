package com.xingtong.spring01ioc.service;


import com.xingtong.spring01ioc.testclass.Person;
import lombok.Data;
import lombok.ToString;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Data
@ToString
@Service
public class UserService {

    /**
     * 精确指定
     * 先用Autowired注入，如果字段太多，就用Qualifier里的那个组件
     */
    @Qualifier("win")
    @Autowired
    Person person1;

    @Autowired
    Person person2;

}
